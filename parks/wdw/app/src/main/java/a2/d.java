package a2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\r\u001a\u00020\f*\u00060\nj\u0002`\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "Lkotlin/Function0;", "", "La2/c;", "trace", "", "c", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)Z", "b", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "a", "(Ljava/lang/StringBuilder;Ljava/util/List;)V", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeStackTrace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTrace.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,134:1\n2632#2,3:135\n1#3:138\n34#4,5:139\n34#4,5:144\n*S KotlinDebug\n*F\n+ 1 ComposeStackTrace.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceKt\n*L\n39#1:135,3\n66#1:139,5\n128#1:144,5\n*E\n"})
public final class d {
    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[PHI: r9
  0x0037: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v14 java.lang.String) binds: [B:5:0x0024, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(@NotNull StringBuilder sb, @NotNull List<ComposeStackTraceFrame> list) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List listAsReversed = CollectionsKt.asReversed(list);
        int size = listAsReversed.size();
        String str = null;
        String str2 = null;
        for (int i6 = 0; i6 < size; i6++) {
            ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) listAsReversed.get(i6);
            x sourceInfo = composeStackTraceFrame.getSourceInfo();
            String functionName = sourceInfo.getFunctionName();
            if (functionName != null) {
                str = functionName;
            } else {
                functionName = sourceInfo.getIsCall() ? "<lambda>" : null;
                if (functionName != null) {
                    str = functionName;
                } else if (str == null) {
                    str = "<unknown function>";
                }
            }
            String sourceFile = sourceInfo.getSourceFile();
            if (sourceFile != null) {
                str2 = sourceFile;
            } else if (str2 == null) {
                str2 = "<unknown file>";
            }
            List<q> listB = sourceInfo.b();
            String str3 = str + '(' + str2 + ':' + ((composeStackTraceFrame.getGroupOffset() == null || composeStackTraceFrame.getGroupOffset().intValue() >= listB.size()) ? "<unknown line>" : String.valueOf(listB.get(composeStackTraceFrame.getGroupOffset().intValue()).getLineNumber())) + ')';
            Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
            if (!sourceInfo.getIsCall()) {
            }
            if (!Intrinsics.areEqual(sourceInfo.getFunctionName(), "rememberCompositionContext") || !Intrinsics.areEqual(sourceInfo.getPackageHash(), "9igjgp")) {
                listCreateListBuilder.add(str3);
            }
        }
        List listAsReversed2 = CollectionsKt.asReversed(CollectionsKt.build(listCreateListBuilder));
        int size2 = listAsReversed2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            sb.append("\tat " + ((String) listAsReversed2.get(i7)));
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
    }

    @NotNull
    public static final Throwable b(@NotNull Throwable th, @NotNull Function0<? extends List<ComposeStackTraceFrame>> function0) {
        c(th, function0);
        return th;
    }

    public static final boolean c(@NotNull Throwable th, @NotNull Function0<? extends List<ComposeStackTraceFrame>> function0) {
        n nVar;
        List suppressedExceptions = ExceptionsKt.getSuppressedExceptions(th);
        boolean z5 = false;
        if (!(suppressedExceptions instanceof Collection) || !suppressedExceptions.isEmpty()) {
            Iterator it = suppressedExceptions.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof n) {
                    return false;
                }
            }
        }
        try {
            List list = (List) function0.invoke();
            boolean zIsEmpty = list.isEmpty();
            z5 = !zIsEmpty;
            nVar = !zIsEmpty ? new n(list) : null;
        } catch (Throwable th2) {
            nVar = th2;
        }
        if (nVar != null) {
            ExceptionsKt.addSuppressed(th, nVar);
        }
        return z5;
    }
}
