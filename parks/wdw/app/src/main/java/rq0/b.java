package rq0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq0.i.a;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010 \u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010#¨\u0006$"}, d2 = {"Lrq0/b;", "Lrq0/i;", "Lhq0/b;", "nodeBuilder", "Lwq0/i;", "tokensCache", "Lrq0/a;", "cancellationToken", "<init>", "(Lhq0/b;Lwq0/i;Lrq0/a;)V", "", "Lrq0/i$a;", "currentNodeChildren", "", "currentTokenPosition", "", "g", "(Lwq0/i;Ljava/util/List;I)V", "Lhq0/a;", "childrenWithWhitespaces", "from", "dx", "exitOffset", "f", "(Lwq0/i;Ljava/util/List;III)V", "Lrq0/i$b;", "event", "d", "(Lrq0/i$b;Ljava/util/List;)V", "", "", "isTopmostNode", "c", "(Lrq0/i$b;Ljava/util/List;Z)Lrq0/i$a;", "Lwq0/i;", "I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInlineBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineBuilder.kt\norg/intellij/markdown/parser/InlineBuilder\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,86:1\n106#2,3:87\n110#2:91\n106#3:90\n*S KotlinDebug\n*F\n+ 1 InlineBuilder.kt\norg/intellij/markdown/parser/InlineBuilder\n*L\n33#1:87,3\n33#1:91\n33#1:90\n*E\n"})
public final class b extends i {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final wq0.i tokensCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int currentTokenPosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull hq0.b bVar, @NotNull wq0.i iVar, @NotNull a aVar) {
        super(bVar, aVar);
        Intrinsics.checkNotNullParameter(bVar, "nodeBuilder");
        Intrinsics.checkNotNullParameter(iVar, "tokensCache");
        Intrinsics.checkNotNullParameter(aVar, "cancellationToken");
        this.tokensCache = iVar;
        this.currentTokenPosition = -1;
    }

    private final void f(wq0.i tokensCache, List<hq0.a> childrenWithWhitespaces, int from, int dx, int exitOffset) {
        wq0.i.a aVar = tokensCache.new a(from);
        int i = 0;
        while (true) {
            int i2 = i + dx;
            if (aVar.j(i2) == null || aVar.k(i2) == exitOffset) {
                break;
            } else {
                i = i2;
            }
        }
        while (i != 0) {
            gq0.a aVarJ = aVar.j(i);
            Intrinsics.checkNotNull(aVarJ);
            childrenWithWhitespaces.addAll(getNodeBuilder().b(aVarJ, aVar.k(i), aVar.k(i + 1)));
            i -= dx;
        }
    }

    private final void g(wq0.i tokensCache, List<i.a> currentNodeChildren, int currentTokenPosition) {
        wq0.i.a aVar = tokensCache.new a(currentTokenPosition);
        qq0.a aVar2 = qq0.a.a;
        if (!(aVar.h() != null)) {
            throw new gq0.d("");
        }
        hq0.b nodeBuilder = getNodeBuilder();
        gq0.a aVarH = aVar.h();
        Intrinsics.checkNotNull(aVarH);
        for (hq0.a aVar3 : nodeBuilder.b(aVarH, aVar.g(), aVar.c())) {
            if (currentNodeChildren != null) {
                currentNodeChildren.add(new i.a(aVar3, aVar.getIndex(), aVar.getIndex() + 1));
            }
        }
    }

    @Override // rq0.i
    @NotNull
    protected i.a c(@NotNull i.b event, @NotNull List<i.a> currentNodeChildren, boolean isTopmostNode) {
        b bVar;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(currentNodeChildren, "currentNodeChildren");
        gq0.a type = event.getInfo().getType();
        int first = event.getInfo().getRange().getFirst();
        int last = event.getInfo().getRange().getLast();
        ArrayList arrayList = new ArrayList(currentNodeChildren.size());
        if (isTopmostNode) {
            f(this.tokensCache, arrayList, first, -1, -1);
            bVar = this;
        } else {
            bVar = this;
        }
        int size = currentNodeChildren.size();
        for (int i = 1; i < size; i++) {
            i.a aVar = currentNodeChildren.get(i - 1);
            i.a aVar2 = currentNodeChildren.get(i);
            arrayList.add(aVar.getAstNode());
            bVar.f(bVar.tokensCache, arrayList, aVar.getEndTokenIndex() - 1, 1, bVar.tokensCache.new a(aVar2.getStartTokenIndex()).g());
        }
        if (!currentNodeChildren.isEmpty()) {
            arrayList.add(((i.a) CollectionsKt.last(currentNodeChildren)).getAstNode());
        }
        if (isTopmostNode) {
            wq0.i iVar = bVar.tokensCache;
            bVar.f(iVar, arrayList, last - 1, 1, iVar.new a(last).g());
        }
        return new i.a(bVar.getNodeBuilder().a(type, arrayList), first, last);
    }

    @Override // rq0.i
    protected void d(@NotNull i.b event, @Nullable List<i.a> currentNodeChildren) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.currentTokenPosition == -1) {
            this.currentTokenPosition = event.getPosition();
        }
        while (this.currentTokenPosition < event.getPosition()) {
            g(this.tokensCache, currentNodeChildren, this.currentTokenPosition);
            this.currentTokenPosition++;
        }
    }
}
