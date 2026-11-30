package l2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedInlineMetadata;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import n1.m;
import n1.w;
import nk0.h;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a>\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "", TextBundle.TEXT_ENTRY, "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Ljava/lang/String;Ln1/m;I)Ljava/lang/String;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "citationIndex", "insertBlock", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCitationContentExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CitationContentExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/CitationContentExtKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n75#2:60\n1282#3,6:61\n1869#4,2:67\n*S KotlinDebug\n*F\n+ 1 CitationContentExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/CitationContentExtKt\n*L\n12#1:60\n14#1:61,6\n32#1:67,2\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CitationContentExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/CitationContentExtKt\n*L\n1#1,328:1\n43#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((CitationMetadata) t).getOffset()), Integer.valueOf(((CitationMetadata) t2).getOffset()));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 CitationContentExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/CitationContentExtKt\n*L\n1#1,328:1\n43#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        final /* synthetic */ Comparator a;

        public b(Comparator comparator) {
            this.a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((CitationMetadata) t).getNumber()), Integer.valueOf(((CitationMetadata) t2).getNumber()));
        }
    }

    @NotNull
    public static final String b(@NotNull CitationContent citationContent, @NotNull String str, @NotNull Function1<? super Integer, String> function1) {
        List inlineMetadata;
        Intrinsics.checkNotNullParameter(citationContent, "<this>");
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(function1, "insertBlock");
        ArrayList<CitationMetadata> arrayList = new ArrayList();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Iterator it = citationContent.getCitations().iterator();
        int length = 0;
        int i = 0;
        while (it.hasNext()) {
            i++;
            CitedDetails.InlineMetadataCitedDetails citedDetails = ((Citation) it.next()).getCitedDetails();
            CitedDetails.InlineMetadataCitedDetails inlineMetadataCitedDetails = citedDetails instanceof CitedDetails.InlineMetadataCitedDetails ? citedDetails : null;
            List inlineMetadata2 = inlineMetadataCitedDetails != null ? inlineMetadataCitedDetails.getInlineMetadata() : null;
            if (inlineMetadata2 == null || inlineMetadata2.isEmpty()) {
                arrayList.add(new CitationMetadata(i, str.length()));
            } else if (inlineMetadataCitedDetails != null && (inlineMetadata = inlineMetadataCitedDetails.getInlineMetadata()) != null) {
                Iterator it2 = inlineMetadata.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new CitationMetadata(i, k.d(((CitedInlineMetadata) it2.next()).getCitedLocationOffset(), spannableStringBuilder.length())));
                }
            }
        }
        CollectionsKt.sortWith(arrayList, new b(new a()));
        for (CitationMetadata citationMetadata : arrayList) {
            String str2 = (String) function1.invoke(Integer.valueOf(citationMetadata.getNumber()));
            spannableStringBuilder.insert(RangesKt.coerceAtMost(citationMetadata.getOffset() + length, spannableStringBuilder.length()), (CharSequence) str2);
            length += str2.length();
        }
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String c(@NotNull CitationContent citationContent, @NotNull String str, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(citationContent, "<this>");
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        if (w.P()) {
            w.Y(259746483, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.insertInlineCitations (CitationContentExt.kt:10)");
        }
        final Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
        boolean zP = mVar.P(context);
        Object objN = mVar.N();
        if (zP || objN == m.a.a()) {
            objN = new Function1() { // from class: sk0.c
                public final Object invoke(Object obj) {
                    return d.d(context, ((Integer) obj).intValue());
                }
            };
            mVar.G(objN);
        }
        String strB = b(citationContent, str, (Function1) objN);
        if (w.P()) {
            w.X();
        }
        return strB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(Context context, int i) {
        return k.c(StringCompanionObject.INSTANCE) + context.getString(h.smi_citation_inline_title, Integer.valueOf(i));
    }
}
