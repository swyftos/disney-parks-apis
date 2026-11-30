package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\b&\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCallToAction;", "Lcom/disney/wdpro/support/views/j;", "<init>", "()V", "", "text", "addLineBreak", "(Ljava/lang/String;)Ljava/lang/String;", "", "words", "addLineBreakLargeText", "(Ljava/util/List;)Ljava/lang/String;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCallToAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCallToAction.kt\ncom/disney/wdpro/eservices_ui/resort/ui/ctas/ResortCallToAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
public abstract class ResortCallToAction extends j {
    private static final int FIRST_WORD_MIN_LENGTH = 8;
    private static final int MAX_CHARACTERS_CONDITION = 8;
    private static final int MAX_WORDS_FOR_LINE_BREAK = 6;
    private static final int MAX_WORDS_PER_LINE = 3;
    private static final int MIN_WORDS_FOR_LINE_BREAK = 3;
    private static final int SHORT_WORD_MAX_LENGTH = 3;

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence addLineBreakLargeText$lambda$1(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return CollectionsKt.joinToString$default(list, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    protected final String addLineBreak(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> listSplit$default = StringsKt.split$default(text, new char[]{' '}, false, 0, 6, (Object) null);
        if (StringsKt.contains$default(text, '\n', false, 2, (Object) null) || listSplit$default.size() < 3) {
            return text;
        }
        if (listSplit$default.size() >= 6) {
            return addLineBreakLargeText(listSplit$default);
        }
        int i = listSplit$default.get(0).length() < 8 ? 2 : 1;
        return CollectionsKt.joinToString$default(listSplit$default.subList(0, i), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "\n" + CollectionsKt.joinToString$default(listSplit$default.subList(i, listSplit$default.size()), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    protected final String addLineBreakLargeText(@NotNull List<String> words) {
        Intrinsics.checkNotNullParameter(words, "words");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : words) {
            if (arrayList2.size() >= 3) {
                arrayList.add(CollectionsKt.toList(arrayList2));
                arrayList2.clear();
            }
            if (arrayList2.isEmpty()) {
                arrayList2.add(str);
            } else if (str.length() <= 3) {
                arrayList2.add(str);
            } else {
                Iterator it = arrayList2.iterator();
                int length = 0;
                while (it.hasNext()) {
                    length += ((String) it.next()).length();
                }
                if (length <= 8) {
                    arrayList2.add(str);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(CollectionsKt.toList(arrayList2));
        }
        return CollectionsKt.joinToString$default(arrayList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.ui.ctas.a
            public final Object invoke(Object obj) {
                return ResortCallToAction.addLineBreakLargeText$lambda$1((List) obj);
            }
        }, 30, (Object) null);
    }
}
