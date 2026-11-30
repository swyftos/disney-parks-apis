package hq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhq0/a;", "Lgq0/a;", EADetailsManagerImpl.TYPE, "a", "(Lhq0/a;Lgq0/a;)Lhq0/a;", "", "allFileText", "b", "(Lhq0/a;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "markdown"}, k = 2, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nASTUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ASTUtil.kt\norg/intellij/markdown/ast/ASTUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n295#2,2:21\n*S KotlinDebug\n*F\n+ 1 ASTUtil.kt\norg/intellij/markdown/ast/ASTUtilKt\n*L\n6#1:21,2\n*E\n"})
public final class d {
    @Nullable
    public static final a a(@NotNull a aVar, @NotNull gq0.a aVar2) {
        Object next;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, EADetailsManagerImpl.TYPE);
        Iterator<T> it = aVar.getChildren().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((a) next).getType(), aVar2)) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    @NotNull
    public static final CharSequence b(@NotNull a aVar, @NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(charSequence, "allFileText");
        return charSequence.subSequence(aVar.getStartOffset(), aVar.getEndOffset());
    }
}
