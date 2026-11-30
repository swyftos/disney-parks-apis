package qq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ-\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR(\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0018\u0010\"\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001fR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R$\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b#\u0010)R$\u0010,\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010)R$\u0010-\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b*\u0010)R\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b.\u0010)¨\u0006/"}, d2 = {"Lqq0/c;", "", "Lqq0/b;", "baseLexer", "<init>", "(Lqq0/b;)V", "", "j", "()Z", "", "c", "()V", "Lgq0/a;", "b", "()Lgq0/a;", "", "originalText", "", "bufferStart", "bufferEnd", "state", "l", "(Ljava/lang/CharSequence;III)V", "a", "buffer", "start", "end", "initialState", "k", "Lqq0/b;", "<set-?>", "Lgq0/a;", "i", EADetailsManagerImpl.TYPE, "nextType", "d", "Ljava/lang/CharSequence;", "f", "()Ljava/lang/CharSequence;", "e", "I", "()I", "g", "h", "tokenStart", "tokenEnd", "getState", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownLexer.kt\norg/intellij/markdown/lexer/MarkdownLexer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public class c {

    @NotNull
    private static final Set<gq0.a> k = SetsKt.setOf(new gq0.a[]{gq0.e.b, gq0.e.N, gq0.e.c, gq0.e.r, gq0.e.I, gq0.e.B, gq0.e.J, gq0.e.K, gq0.e.M});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b baseLexer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private gq0.a type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private gq0.a nextType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private CharSequence originalText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int bufferStart;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int bufferEnd;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int tokenStart;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int tokenEnd;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int state;

    public c(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "baseLexer");
        this.baseLexer = bVar;
        this.originalText = "";
        this.state = bVar.getState();
    }

    private final gq0.a b() {
        return this.baseLexer.a();
    }

    private final void c() {
        gq0.a aVar;
        do {
            this.tokenEnd = this.baseLexer.b();
            gq0.a aVarB = b();
            this.nextType = aVarB;
            aVar = this.type;
            if (!Intrinsics.areEqual(aVarB, aVar) || aVar == null) {
                return;
            }
        } while (k.contains(aVar));
    }

    private final boolean j() {
        gq0.a aVar = this.nextType;
        this.type = aVar;
        this.tokenStart = this.tokenEnd;
        if (aVar == null) {
            return false;
        }
        c();
        return true;
    }

    public static /* synthetic */ void m(c cVar, CharSequence charSequence, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = charSequence.length();
        }
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        cVar.l(charSequence, i, i2, i3);
    }

    public final boolean a() {
        return j();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getBufferEnd() {
        return this.bufferEnd;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getBufferStart() {
        return this.bufferStart;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getOriginalText() {
        return this.originalText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getTokenEnd() {
        return this.tokenEnd;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getTokenStart() {
        return this.tokenStart;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final gq0.a getType() {
        return this.type;
    }

    public final void k(@NotNull CharSequence buffer, int start, int end, int initialState) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.originalText = buffer;
        this.bufferStart = start;
        this.bufferEnd = end;
        this.baseLexer.c(buffer, start, end, initialState);
        this.type = b();
        this.tokenStart = this.baseLexer.d();
    }

    public final void l(@NotNull CharSequence originalText, int bufferStart, int bufferEnd, int state) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        k(originalText, bufferStart, bufferEnd, state);
        c();
    }
}
