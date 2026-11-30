package p009p0;

import android.view.KeyEvent;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import b1.n1;
import b1.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import o3.TextFieldValue;
import o3.i0;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import r2.b;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/e;", "Lp0/s2;", "state", "Lb1/n1;", "manager", "Lo3/t0;", "value", "Lkotlin/Function1;", "", "onValueChange", "", "editable", "singleLine", "Lo3/i0;", "offsetMapping", "Lp0/x5;", "undoManager", "Lo3/t;", "imeAction", "a", "(Landroidx/compose/ui/e;Lp0/s2;Lb1/n1;Lo3/t0;Lkotlin/jvm/functions/Function1;ZZLo3/i0;Lp0/x5;I)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt$textFieldKeyInput$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,274:1\n1282#2,6:275\n1282#2,6:281\n1282#2,6:287\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt$textFieldKeyInput$2\n*L\n256#1:275,6\n257#1:281,6\n272#1:287,6\n*E\n"})
    static final class a implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s2 f20556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n1 f20557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f20558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f20559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f20560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i0 f20561f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ x5 f20562g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<TextFieldValue, Unit> f20563h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f20564i;

        /* JADX INFO: renamed from: p0.h4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class C0243a extends FunctionReferenceImpl implements Function1<b, Boolean> {
            C0243a(Object obj) {
                super(1, obj, g4.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            }

            public final Boolean a(KeyEvent keyEvent) {
                return Boolean.valueOf(((g4) ((CallableReference) this).receiver).o(keyEvent));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return a(((b) obj).getNativeKeyEvent());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(s2 s2Var, n1 n1Var, TextFieldValue textFieldValue, boolean z5, boolean z6, i0 i0Var, x5 x5Var, Function1<? super TextFieldValue, Unit> function1, int i6) {
            this.f20556a = s2Var;
            this.f20557b = n1Var;
            this.f20558c = textFieldValue;
            this.f20559d = z5;
            this.f20560e = z6;
            this.f20561f = i0Var;
            this.f20562g = x5Var;
            this.f20563h = function1;
            this.f20564i = i6;
        }

        public final e a(e eVar, m mVar, int i6) {
            mVar.s(851809892);
            if (w.P()) {
                w.Y(851809892, i6, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:255)");
            }
            Object objN = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new n2();
                mVar.G(objN);
            }
            n2 n2Var = (n2) objN;
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = new v1();
                mVar.G(objN2);
            }
            g4 g4Var = new g4(this.f20556a, this.f20557b, this.f20558c, this.f20559d, this.f20560e, n2Var, this.f20561f, this.f20562g, (v1) objN2, null, this.f20563h, this.f20564i, 512, null);
            e.Companion companion2 = e.INSTANCE;
            boolean zP = mVar.P(g4Var);
            Object objN3 = mVar.N();
            if (zP || objN3 == companion.a()) {
                objN3 = new C0243a(g4Var);
                mVar.G(objN3);
            }
            e eVarA = androidx.compose.ui.input.key.a.a(companion2, (KFunction) objN3);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarA;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final e a(@NotNull e eVar, @NotNull s2 s2Var, @NotNull n1 n1Var, @NotNull TextFieldValue textFieldValue, @NotNull Function1<? super TextFieldValue, Unit> function1, boolean z5, boolean z6, @NotNull i0 i0Var, @NotNull x5 x5Var, int i6) {
        return c.c(eVar, null, new a(s2Var, n1Var, textFieldValue, z5, z6, i0Var, x5Var, function1, i6), 1, null);
    }
}
