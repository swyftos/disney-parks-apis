package o3;

import j3.e3;
import j3.f3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\b*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R$\u0010 \u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lo3/m;", "", "<init>", "()V", "", "Lo3/j;", "editCommands", "failedCommand", "", "c", "(Ljava/util/List;Lo3/j;)Ljava/lang/String;", "f", "(Lo3/j;)Ljava/lang/String;", "Lo3/t0;", "value", "Lo3/b1;", "textInputSession", "", "e", "(Lo3/t0;Lo3/b1;)V", "b", "(Ljava/util/List;)Lo3/t0;", "g", "()Lo3/t0;", "a", "Lo3/t0;", "getMBufferState$ui_text", "mBufferState", "Lo3/n;", "Lo3/n;", "getMBuffer$ui_text", "()Lo3/n;", "mBuffer", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditProcessor.kt\nandroidx/compose/ui/text/input/EditProcessor\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n35#2,5:170\n1#3:175\n*S KotlinDebug\n*F\n+ 1 EditProcessor.kt\nandroidx/compose/ui/text/input/EditProcessor\n*L\n101#1:170,5\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private TextFieldValue mBufferState = new TextFieldValue(j3.g.f(), e3.INSTANCE.a(), (e3) null, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private n mBuffer = new n(this.mBufferState.getText(), this.mBufferState.getSelection(), null);

    private final String c(List<? extends j> editCommands, final j failedCommand) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.h() + ", composition=" + this.mBuffer.d() + ", selection=" + ((Object) e3.q(this.mBuffer.i())) + "):");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        CollectionsKt.joinTo$default(editCommands, sb, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: o3.l
            public final Object invoke(Object obj) {
                return m.d(failedCommand, this, (j) obj);
            }
        }, 60, (Object) null);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(j jVar, m mVar, j jVar2) {
        return (jVar == jVar2 ? " > " : "   ") + mVar.f(jVar2);
    }

    private final String f(j jVar) {
        if (jVar instanceof CommitTextCommand) {
            StringBuilder sb = new StringBuilder();
            sb.append("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) jVar;
            sb.append(commitTextCommand.c().length());
            sb.append(", newCursorPosition=");
            sb.append(commitTextCommand.getNewCursorPosition());
            sb.append(')');
            return sb.toString();
        }
        if (jVar instanceof SetComposingTextCommand) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) jVar;
            sb2.append(setComposingTextCommand.c().length());
            sb2.append(", newCursorPosition=");
            sb2.append(setComposingTextCommand.getNewCursorPosition());
            sb2.append(')');
            return sb2.toString();
        }
        if (jVar instanceof SetComposingRegionCommand) {
            return ((SetComposingRegionCommand) jVar).toString();
        }
        if (jVar instanceof DeleteSurroundingTextCommand) {
            return ((DeleteSurroundingTextCommand) jVar).toString();
        }
        if (jVar instanceof DeleteSurroundingTextInCodePointsCommand) {
            return ((DeleteSurroundingTextInCodePointsCommand) jVar).toString();
        }
        if (jVar instanceof SetSelectionCommand) {
            return ((SetSelectionCommand) jVar).toString();
        }
        if (jVar instanceof p) {
            return ((p) jVar).toString();
        }
        if (jVar instanceof a) {
            return ((a) jVar).toString();
        }
        if (jVar instanceof b0) {
            return ((b0) jVar).toString();
        }
        if (jVar instanceof g) {
            return ((g) jVar).toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Unknown EditCommand: ");
        String simpleName = Reflection.getOrCreateKotlinClass(jVar.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "{anonymous EditCommand}";
        }
        sb3.append(simpleName);
        return sb3.toString();
    }

    @NotNull
    public final TextFieldValue b(@NotNull List<? extends j> editCommands) {
        j jVar = null;
        try {
            int size = editCommands.size();
            int i6 = 0;
            j jVar2 = null;
            while (i6 < size) {
                try {
                    j jVar3 = editCommands.get(i6);
                    try {
                        jVar3.a(this.mBuffer);
                        i6++;
                        jVar2 = jVar3;
                    } catch (Exception e6) {
                        e = e6;
                        jVar = jVar3;
                        throw new RuntimeException(c(editCommands, jVar), e);
                    }
                } catch (Exception e7) {
                    e = e7;
                    jVar = jVar2;
                }
            }
            j3.e eVarS = this.mBuffer.s();
            long jI = this.mBuffer.i();
            e3 e3VarB = e3.b(jI);
            e3VarB.getPackedValue();
            e3 e3Var = e3.m(this.mBufferState.getSelection()) ? null : e3VarB;
            TextFieldValue textFieldValue = new TextFieldValue(eVarS, e3Var != null ? e3Var.getPackedValue() : f3.b(e3.k(jI), e3.l(jI)), this.mBuffer.d(), (DefaultConstructorMarker) null);
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e8) {
            e = e8;
        }
    }

    public final void e(@NotNull TextFieldValue value, @Nullable b1 textInputSession) {
        boolean zAreEqual = Intrinsics.areEqual(value.getComposition(), this.mBuffer.d());
        boolean z5 = true;
        boolean z6 = false;
        if (!Intrinsics.areEqual(this.mBufferState.getText().getText(), value.getText().getText())) {
            this.mBuffer = new n(value.getText(), value.getSelection(), null);
        } else if (e3.g(this.mBufferState.getSelection(), value.getSelection())) {
            z5 = false;
        } else {
            this.mBuffer.p(e3.l(value.getSelection()), e3.k(value.getSelection()));
            z6 = true;
            z5 = false;
        }
        if (value.getComposition() == null) {
            this.mBuffer.a();
        } else if (!e3.h(value.getComposition().getPackedValue())) {
            this.mBuffer.n(e3.l(value.getComposition().getPackedValue()), e3.k(value.getComposition().getPackedValue()));
        }
        if (z5 || (!z6 && !zAreEqual)) {
            this.mBuffer.a();
            value = TextFieldValue.h(value, null, 0L, null, 3, null);
        }
        TextFieldValue textFieldValue = this.mBufferState;
        this.mBufferState = value;
        if (textInputSession != null) {
            textInputSession.d(textFieldValue, value);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextFieldValue getMBufferState() {
        return this.mBufferState;
    }
}
