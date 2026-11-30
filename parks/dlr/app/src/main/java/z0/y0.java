package z0;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.ui.platform.j3;
import j3.TextLayoutInput;
import j3.TextLayoutResult;
import j3.e3;
import j3.f3;
import j3.v2;
import j3.z2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import o3.CommitTextCommand;
import o3.DeleteSurroundingTextCommand;
import o3.SetSelectionCommand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p009p0.s2;
import p009p0.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0016\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001b\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010 \u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\"\u0010#JA\u0010'\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b'\u0010(J9\u0010*\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b*\u0010+JA\u0010-\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b-\u0010.J3\u00101\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u0015\u001a\u0002002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b1\u00102J5\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b5\u00106J;\u00109\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00108\u001a\u0002072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b9\u0010:J+\u0010<\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020;2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b<\u0010=J\u0013\u0010?\u001a\u00020>*\u00020\rH\u0002¢\u0006\u0004\b?\u0010@JC\u0010A\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020;2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0000¢\u0006\u0004\bA\u0010BJ/\u0010F\u001a\u000207*\u00020\u00042\u0006\u0010\u0006\u001a\u00020C2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010E\u001a\u0004\u0018\u00010DH\u0000¢\u0006\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lz0/y0;", "", "<init>", "()V", "Lp0/s2;", "Landroid/view/inputmethod/SelectGesture;", "gesture", "Lb1/n1;", "textSelectionManager", "Lkotlin/Function1;", "Lo3/j;", "", "editCommandConsumer", "", "m", "(Lp0/s2;Landroid/view/inputmethod/SelectGesture;Lb1/n1;Lkotlin/jvm/functions/Function1;)I", "textFieldSelectionManager", "t", "(Lp0/s2;Landroid/view/inputmethod/SelectGesture;Lb1/n1;)V", "Landroid/view/inputmethod/DeleteGesture;", "Lj3/e;", "text", "d", "(Lp0/s2;Landroid/view/inputmethod/DeleteGesture;Lj3/e;Lkotlin/jvm/functions/Function1;)I", "p", "(Lp0/s2;Landroid/view/inputmethod/DeleteGesture;Lb1/n1;)V", "Landroid/view/inputmethod/SelectRangeGesture;", "n", "(Lp0/s2;Landroid/view/inputmethod/SelectRangeGesture;Lb1/n1;Lkotlin/jvm/functions/Function1;)I", "u", "(Lp0/s2;Landroid/view/inputmethod/SelectRangeGesture;Lb1/n1;)V", "Landroid/view/inputmethod/DeleteRangeGesture;", "e", "(Lp0/s2;Landroid/view/inputmethod/DeleteRangeGesture;Lj3/e;Lkotlin/jvm/functions/Function1;)I", "q", "(Lp0/s2;Landroid/view/inputmethod/DeleteRangeGesture;Lb1/n1;)V", "Landroid/view/inputmethod/JoinOrSplitGesture;", "Landroidx/compose/ui/platform/j3;", "viewConfiguration", "j", "(Lp0/s2;Landroid/view/inputmethod/JoinOrSplitGesture;Lj3/e;Landroidx/compose/ui/platform/j3;Lkotlin/jvm/functions/Function1;)I", "Landroid/view/inputmethod/InsertGesture;", "h", "(Lp0/s2;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/ui/platform/j3;Lkotlin/jvm/functions/Function1;)I", "Landroid/view/inputmethod/RemoveSpaceGesture;", "k", "(Lp0/s2;Landroid/view/inputmethod/RemoveSpaceGesture;Lj3/e;Landroidx/compose/ui/platform/j3;Lkotlin/jvm/functions/Function1;)I", "offset", "", "i", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lj3/e3;", "range", "o", "(JLb1/n1;Lkotlin/jvm/functions/Function1;)V", "", "adjustRange", "f", "(JLj3/e;ZLkotlin/jvm/functions/Function1;)V", "Landroid/view/inputmethod/HandwritingGesture;", "c", "(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I", "Lj3/v2;", "v", "(I)I", "g", "(Lp0/s2;Landroid/view/inputmethod/HandwritingGesture;Lb1/n1;Landroidx/compose/ui/platform/j3;Lkotlin/jvm/functions/Function1;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "r", "(Lp0/s2;Landroid/view/inputmethod/PreviewableHandwritingGesture;Lb1/n1;Landroid/os/CancellationSignal;)Z", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandwritingGesture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGestureApi34\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 4 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,1099:1\n1#2:1100\n319#3,6:1101\n327#3,3:1115\n330#3:1124\n319#3,6:1125\n327#3,3:1139\n330#3:1148\n319#3,6:1149\n327#3,3:1163\n330#3:1172\n270#4,8:1107\n279#4,6:1118\n270#4,8:1131\n279#4,6:1142\n270#4,8:1155\n279#4,6:1166\n*S KotlinDebug\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGestureApi34\n*L\n353#1:1101,6\n353#1:1115,3\n353#1:1124\n367#1:1125,6\n367#1:1139,3\n367#1:1148\n92#1:1149,6\n92#1:1163,3\n92#1:1172\n353#1:1107,8\n353#1:1118,6\n367#1:1131,8\n367#1:1142,6\n92#1:1155,8\n92#1:1166,6\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y0 f23225a = new y0();

    private y0() {
    }

    private final int c(HandwritingGesture gesture, Function1<? super o3.j, Unit> editCommandConsumer) {
        String fallbackText = gesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        editCommandConsumer.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    private final int d(s2 s2Var, DeleteGesture deleteGesture, j3.e eVar, Function1<? super o3.j, Unit> function1) {
        int iV = v(deleteGesture.getGranularity());
        long jR = z0.r(s2Var, androidx.compose.ui.graphics.p1.f(deleteGesture.getDeletionArea()), iV, z2.INSTANCE.h());
        if (e3.h(jR)) {
            return f23225a.c(deleteGesture, function1);
        }
        f(jR, eVar, v2.d(iV, v2.INSTANCE.b()), function1);
        return 1;
    }

    private final int e(s2 s2Var, DeleteRangeGesture deleteRangeGesture, j3.e eVar, Function1<? super o3.j, Unit> function1) {
        int iV = v(deleteRangeGesture.getGranularity());
        long jS = z0.s(s2Var, androidx.compose.ui.graphics.p1.f(deleteRangeGesture.getDeletionStartArea()), androidx.compose.ui.graphics.p1.f(deleteRangeGesture.getDeletionEndArea()), iV, z2.INSTANCE.h());
        if (e3.h(jS)) {
            return f23225a.c(deleteRangeGesture, function1);
        }
        f(jS, eVar, v2.d(iV, v2.INSTANCE.b()), function1);
        return 1;
    }

    private final void f(long range, j3.e text, boolean adjustRange, Function1<? super o3.j, Unit> editCommandConsumer) {
        if (adjustRange) {
            range = z0.j(range, text);
        }
        editCommandConsumer.invoke(z0.k(new SetSelectionCommand(e3.i(range), e3.i(range)), new DeleteSurroundingTextCommand(e3.j(range), 0)));
    }

    private final int h(s2 s2Var, InsertGesture insertGesture, j3 j3Var, Function1<? super o3.j, Unit> function1) {
        z4 z4VarN;
        TextLayoutResult value;
        if (j3Var == null) {
            return c(insertGesture, function1);
        }
        int iN = z0.n(s2Var, z0.z(insertGesture.getInsertionPoint()), j3Var);
        if (iN == -1 || !((z4VarN = s2Var.n()) == null || (value = z4VarN.getValue()) == null || !z0.t(value, iN))) {
            return c(insertGesture, function1);
        }
        i(iN, insertGesture.getTextToInsert(), function1);
        return 1;
    }

    private final void i(int offset, String text, Function1<? super o3.j, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(z0.k(new SetSelectionCommand(offset, offset), new CommitTextCommand(text, 1)));
    }

    private final int j(s2 s2Var, JoinOrSplitGesture joinOrSplitGesture, j3.e eVar, j3 j3Var, Function1<? super o3.j, Unit> function1) {
        z4 z4VarN;
        TextLayoutResult value;
        if (j3Var == null) {
            return c(joinOrSplitGesture, function1);
        }
        int iN = z0.n(s2Var, z0.z(joinOrSplitGesture.getJoinOrSplitPoint()), j3Var);
        if (iN == -1 || !((z4VarN = s2Var.n()) == null || (value = z4VarN.getValue()) == null || !z0.t(value, iN))) {
            return c(joinOrSplitGesture, function1);
        }
        long jY = z0.y(eVar, iN);
        if (e3.h(jY)) {
            i(e3.n(jY), " ", function1);
        } else {
            f(jY, eVar, false, function1);
        }
        return 1;
    }

    private final int k(s2 s2Var, RemoveSpaceGesture removeSpaceGesture, j3.e eVar, j3 j3Var, Function1<? super o3.j, Unit> function1) {
        z4 z4VarN = s2Var.n();
        long jP = z0.p(z4VarN != null ? z4VarN.getValue() : null, z0.z(removeSpaceGesture.getStartPoint()), z0.z(removeSpaceGesture.getEndPoint()), s2Var.m(), j3Var);
        if (e3.h(jP)) {
            return f23225a.c(removeSpaceGesture, function1);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        String strReplace = new Regex("\\s+").replace(f3.e(eVar, jP), new Function1() { // from class: z0.x0
            public final Object invoke(Object obj) {
                return y0.l(intRef, intRef2, (MatchResult) obj);
            }
        });
        if (intRef.element == -1 || intRef2.element == -1) {
            return c(removeSpaceGesture, function1);
        }
        int iN = e3.n(jP) + intRef.element;
        int iN2 = e3.n(jP) + intRef2.element;
        String strSubstring = strReplace.substring(intRef.element, strReplace.length() - (e3.j(jP) - intRef2.element));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        function1.invoke(z0.k(new SetSelectionCommand(iN, iN2), new CommitTextCommand(strSubstring, 1)));
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(Ref.IntRef intRef, Ref.IntRef intRef2, MatchResult matchResult) {
        if (intRef.element == -1) {
            intRef.element = matchResult.getRange().getFirst();
        }
        intRef2.element = matchResult.getRange().getLast() + 1;
        return "";
    }

    private final int m(s2 s2Var, SelectGesture selectGesture, b1.n1 n1Var, Function1<? super o3.j, Unit> function1) {
        long jR = z0.r(s2Var, androidx.compose.ui.graphics.p1.f(selectGesture.getSelectionArea()), v(selectGesture.getGranularity()), z2.INSTANCE.h());
        if (e3.h(jR)) {
            return f23225a.c(selectGesture, function1);
        }
        o(jR, n1Var, function1);
        return 1;
    }

    private final int n(s2 s2Var, SelectRangeGesture selectRangeGesture, b1.n1 n1Var, Function1<? super o3.j, Unit> function1) {
        long jS = z0.s(s2Var, androidx.compose.ui.graphics.p1.f(selectRangeGesture.getSelectionStartArea()), androidx.compose.ui.graphics.p1.f(selectRangeGesture.getSelectionEndArea()), v(selectRangeGesture.getGranularity()), z2.INSTANCE.h());
        if (e3.h(jS)) {
            return f23225a.c(selectRangeGesture, function1);
        }
        o(jS, n1Var, function1);
        return 1;
    }

    private final void o(long range, b1.n1 textSelectionManager, Function1<? super o3.j, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(new SetSelectionCommand(e3.n(range), e3.i(range)));
        if (textSelectionManager != null) {
            textSelectionManager.H(true);
        }
    }

    private final void p(s2 s2Var, DeleteGesture deleteGesture, b1.n1 n1Var) {
        if (n1Var != null) {
            n1Var.y0(z0.r(s2Var, androidx.compose.ui.graphics.p1.f(deleteGesture.getDeletionArea()), v(deleteGesture.getGranularity()), z2.INSTANCE.h()));
        }
    }

    private final void q(s2 s2Var, DeleteRangeGesture deleteRangeGesture, b1.n1 n1Var) {
        if (n1Var != null) {
            n1Var.y0(z0.s(s2Var, androidx.compose.ui.graphics.p1.f(deleteRangeGesture.getDeletionStartArea()), androidx.compose.ui.graphics.p1.f(deleteRangeGesture.getDeletionEndArea()), v(deleteRangeGesture.getGranularity()), z2.INSTANCE.h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(b1.n1 n1Var) {
        if (n1Var != null) {
            n1Var.z();
        }
    }

    private final void t(s2 s2Var, SelectGesture selectGesture, b1.n1 n1Var) {
        if (n1Var != null) {
            n1Var.K0(z0.r(s2Var, androidx.compose.ui.graphics.p1.f(selectGesture.getSelectionArea()), v(selectGesture.getGranularity()), z2.INSTANCE.h()));
        }
    }

    private final void u(s2 s2Var, SelectRangeGesture selectRangeGesture, b1.n1 n1Var) {
        if (n1Var != null) {
            n1Var.K0(z0.s(s2Var, androidx.compose.ui.graphics.p1.f(selectRangeGesture.getSelectionStartArea()), androidx.compose.ui.graphics.p1.f(selectRangeGesture.getSelectionEndArea()), v(selectRangeGesture.getGranularity()), z2.INSTANCE.h()));
        }
    }

    private final int v(int i6) {
        if (i6 != 1) {
            return i6 != 2 ? v2.INSTANCE.a() : v2.INSTANCE.a();
        }
        return v2.INSTANCE.b();
    }

    public final int g(@NotNull s2 s2Var, @NotNull HandwritingGesture handwritingGesture, @Nullable b1.n1 n1Var, @Nullable j3 j3Var, @NotNull Function1<? super o3.j, Unit> function1) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        j3.e untransformedText = s2Var.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        z4 z4VarN = s2Var.n();
        if (!Intrinsics.areEqual(untransformedText, (z4VarN == null || (value = z4VarN.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (i0.a(handwritingGesture)) {
            return m(s2Var, n0.a(handwritingGesture), n1Var, function1);
        }
        if (o0.a(handwritingGesture)) {
            return d(s2Var, p0.a(handwritingGesture), untransformedText, function1);
        }
        if (q0.a(handwritingGesture)) {
            return n(s2Var, r0.a(handwritingGesture), n1Var, function1);
        }
        if (s0.a(handwritingGesture)) {
            return e(s2Var, t0.a(handwritingGesture), untransformedText, function1);
        }
        if (l0.a(handwritingGesture)) {
            return j(s2Var, m0.a(handwritingGesture), untransformedText, j3Var, function1);
        }
        if (u0.a(handwritingGesture)) {
            return h(s2Var, v0.a(handwritingGesture), j3Var, function1);
        }
        if (j0.a(handwritingGesture)) {
            return k(s2Var, k0.a(handwritingGesture), untransformedText, j3Var, function1);
        }
        return 2;
    }

    public final boolean r(@NotNull s2 s2Var, @NotNull PreviewableHandwritingGesture previewableHandwritingGesture, @Nullable final b1.n1 n1Var, @Nullable CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        j3.e untransformedText = s2Var.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        z4 z4VarN = s2Var.n();
        if (!Intrinsics.areEqual(untransformedText, (z4VarN == null || (value = z4VarN.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (i0.a(previewableHandwritingGesture)) {
            t(s2Var, n0.a(previewableHandwritingGesture), n1Var);
        } else if (o0.a(previewableHandwritingGesture)) {
            p(s2Var, p0.a(previewableHandwritingGesture), n1Var);
        } else if (q0.a(previewableHandwritingGesture)) {
            u(s2Var, r0.a(previewableHandwritingGesture), n1Var);
        } else {
            if (!s0.a(previewableHandwritingGesture)) {
                return false;
            }
            q(s2Var, t0.a(previewableHandwritingGesture), n1Var);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: z0.w0
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                y0.s(n1Var);
            }
        });
        return true;
    }
}
