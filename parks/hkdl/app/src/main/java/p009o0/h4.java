package p009o0;

import a1.n1;
import a1.n2;
import android.view.KeyEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l3.TextFieldValue;
import l3.i0;
import o2.b;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lo0/s2;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "La1/n1;", "manager", "Ll3/t0;", "value", "Lkotlin/Function1;", "", "onValueChange", "", "editable", "singleLine", "Ll3/i0;", "offsetMapping", "Lo0/x5;", "undoManager", "Ll3/t;", "imeAction", "a", "(Landroidx/compose/ui/Modifier;Lo0/s2;La1/n1;Ll3/t0;Lkotlin/jvm/functions/Function1;ZZLl3/i0;Lo0/x5;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt$textFieldKeyInput$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,274:1\n1282#2,6:275\n1282#2,6:281\n1282#2,6:287\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt$textFieldKeyInput$2\n*L\n256#1:275,6\n257#1:281,6\n272#1:287,6\n*E\n"})
    static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s2 f20060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n1 f20061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f20062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f20063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f20064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i0 f20065f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ x5 f20066g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<TextFieldValue, Unit> f20067h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f20068i;

        /* JADX INFO: renamed from: o0.h4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class C0251a extends FunctionReferenceImpl implements Function1<b, Boolean> {
            C0251a(Object obj) {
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
        a(s2 s2Var, n1 n1Var, TextFieldValue textFieldValue, boolean z6, boolean z7, i0 i0Var, x5 x5Var, Function1<? super TextFieldValue, Unit> function1, int i6) {
            this.f20060a = s2Var;
            this.f20061b = n1Var;
            this.f20062c = textFieldValue;
            this.f20063d = z6;
            this.f20064e = z7;
            this.f20065f = i0Var;
            this.f20066g = x5Var;
            this.f20067h = function1;
            this.f20068i = i6;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(851809892);
            if (d.P()) {
                d.Y(851809892, i6, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:255)");
            }
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new n2();
                composer.I(objO);
            }
            n2 n2Var = (n2) objO;
            Object objO2 = composer.O();
            if (objO2 == companion.a()) {
                objO2 = new v1();
                composer.I(objO2);
            }
            g4 g4Var = new g4(this.f20060a, this.f20061b, this.f20062c, this.f20063d, this.f20064e, n2Var, this.f20065f, this.f20066g, (v1) objO2, null, this.f20067h, this.f20068i, 512, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zR = composer.R(g4Var);
            Object objO3 = composer.O();
            if (zR || objO3 == companion.a()) {
                objO3 = new C0251a(g4Var);
                composer.I(objO3);
            }
            Modifier modifierA = androidx.compose.ui.input.key.a.a(companion2, (KFunction) objO3);
            if (d.P()) {
                d.X();
            }
            composer.t();
            return modifierA;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier a(Modifier modifier, s2 s2Var, n1 n1Var, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, boolean z6, boolean z7, i0 i0Var, x5 x5Var, int i6) {
        return c.c(modifier, null, new a(s2Var, n1Var, textFieldValue, z6, z7, i0Var, x5Var, function1, i6), 1, null);
    }
}
