package com.salesforce.android.smi.database.room;

import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import com.salesforce.android.smi.database.room.CoreDatabase;
import hh0.v1;
import java.util.Arrays;
import jh0.b5;
import jh0.f6;
import jh0.g5;
import jh0.k2;
import jh0.k6;
import jh0.l;
import jh0.l4;
import jh0.l5;
import jh0.p6;
import jh0.q;
import jh0.q4;
import jh0.u5;
import jh0.u6;
import jh0.v;
import jh0.v4;
import jh0.y;
import jh0.z5;
import jh0.z6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import mh0.f;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import nh0.a;
import nh0.k;
import oh0.o0;
import oh0.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph0.e0;
import ph0.j0;
import ph0.u;
import ph0.z;
import qh0.d;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000 \u009c\u00012\u00020\u0001:\u0002\u009c\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H&¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H&¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H&¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH&¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH&¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH&¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH&¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH&¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH&¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH&¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H&¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H&¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH&¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH&¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH&¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH&¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH&¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH&¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020sH&¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH&¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH&¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u00020|H&¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH&¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0083\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H&¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H&¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H&¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0092\u0001\u001a\u00030\u0091\u0001H&¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0013\u0010\u0095\u0001\u001a\u00030\u0094\u0001H&¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0013\u0010\u0098\u0001\u001a\u00030\u0097\u0001H&¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0013\u0010\u009a\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Ljh0/v4;", "w", "()Ljh0/v4;", "Ljh0/l5;", "O", "()Ljh0/l5;", "Ljh0/u5;", "R", "()Ljh0/u5;", "Ljh0/v;", "o", "()Ljh0/v;", "Ljh0/z5;", "S", "()Ljh0/z5;", "Ljh0/q;", "i", "()Ljh0/q;", "Ljh0/y;", "p", "()Ljh0/y;", "Ljh0/k2;", "q", "()Ljh0/k2;", "Ljh0/g5;", "N", "()Ljh0/g5;", "Ljh0/b5;", "y", "()Ljh0/b5;", "Ljh0/f6;", "U", "()Ljh0/f6;", "Ljh0/k6;", "V", "()Ljh0/k6;", "Ljh0/p6;", "X", "()Ljh0/p6;", "Ljh0/u6;", "Z", "()Ljh0/u6;", "Lkh0/a;", "e", "()Lkh0/a;", "Lkh0/u;", "T", "()Lkh0/u;", "Lkh0/p;", "Q", "()Lkh0/p;", "Lkh0/f;", "g", "()Lkh0/f;", "Lkh0/k;", "M", "()Lkh0/k;", "Lkh0/z;", "c0", "()Lkh0/z;", "Ljh0/l4;", "t", "()Ljh0/l4;", "Ljh0/q4;", "u", "()Ljh0/q4;", "Ljh0/z6;", "b0", "()Ljh0/z6;", "Loh0/p;", "G", "()Loh0/p;", "Loh0/j0;", "Y", "()Loh0/j0;", "Loh0/e0;", "W", "()Loh0/e0;", "Loh0/a;", "v", "()Loh0/a;", "Loh0/o0;", "a0", "()Loh0/o0;", "Loh0/z;", "K", "()Loh0/z;", "Loh0/f;", "E", "()Loh0/f;", "Loh0/u;", "J", "()Loh0/u;", "Loh0/k;", "F", "()Loh0/k;", "Llh0/a;", "j", "()Llh0/a;", "Llh0/p;", "m", "()Llh0/p;", "Llh0/f;", "k", "()Llh0/f;", "Llh0/k;", "l", "()Llh0/k;", "Lnh0/f;", "C", "()Lnh0/f;", "Lnh0/a;", "B", "()Lnh0/a;", "Lnh0/k;", "D", "()Lnh0/k;", "Lmh0/f;", "A", "()Lmh0/f;", "Lmh0/a;", "z", "()Lmh0/a;", "Ljh0/l;", "f", "()Ljh0/l;", "Lph0/k;", "s", "()Lph0/k;", "Lph0/f;", "r", "()Lph0/f;", "Lph0/p;", "x", "()Lph0/p;", "Lph0/j0;", "P", "()Lph0/j0;", "Lph0/u;", "H", "()Lph0/u;", "Lph0/z;", "I", "()Lph0/z;", "Lph0/a;", "h", "()Lph0/a;", "Lph0/e0;", "L", "()Lph0/e0;", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CoreDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.salesforce.android.smi.database.room.CoreDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase$a;", "Lhh0/v1;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "<init>", "()V", "", "DATABASE_VERSION", "I", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends v1<CoreDatabase> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CoreDatabase s(Context context, String str, SupportOpenHelperFactory supportOpenHelperFactory) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "dbName");
            Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportFactory");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            f0.a aVarH = x.a(applicationContext, CoreDatabase.class, str).i(supportOpenHelperFactory).h(true);
            i9.b[] allMigrations = d.INSTANCE.j(context).getAllMigrations();
            return (CoreDatabase) aVarH.b((i9.b[]) Arrays.copyOf(allMigrations, allMigrations.length)).e();
        }

        private Companion() {
            super(null, new Function3() { // from class: hh0.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CoreDatabase.Companion.s((Context) obj, (String) obj2, (SupportOpenHelperFactory) obj3);
                }
            }, 14);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/database/room/CoreDatabase;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.CoreDatabase$clear$2", f = "CoreDatabase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super CoreDatabase>, Object> {
        int o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoreDatabase.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoreDatabase coreDatabase = CoreDatabase.this;
            coreDatabase.clearAllTables();
            return coreDatabase;
        }

        public final Object invoke(p0 p0Var, Continuation<? super CoreDatabase> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public abstract f A();

    @NotNull
    public abstract a B();

    @NotNull
    public abstract nh0.f C();

    @NotNull
    public abstract k D();

    @NotNull
    public abstract oh0.f E();

    @NotNull
    public abstract oh0.k F();

    @NotNull
    public abstract p G();

    @NotNull
    public abstract u H();

    @NotNull
    public abstract z I();

    @NotNull
    public abstract oh0.u J();

    @NotNull
    public abstract oh0.z K();

    @NotNull
    public abstract e0 L();

    @NotNull
    public abstract kh0.k M();

    @NotNull
    public abstract g5 N();

    @NotNull
    public abstract l5 O();

    @NotNull
    public abstract j0 P();

    @NotNull
    public abstract kh0.p Q();

    @NotNull
    public abstract u5 R();

    @NotNull
    public abstract z5 S();

    @NotNull
    public abstract kh0.u T();

    @NotNull
    public abstract f6 U();

    @NotNull
    public abstract k6 V();

    @NotNull
    public abstract oh0.e0 W();

    @NotNull
    public abstract p6 X();

    @NotNull
    public abstract oh0.j0 Y();

    @NotNull
    public abstract u6 Z();

    @NotNull
    public abstract o0 a0();

    @NotNull
    public abstract z6 b0();

    @NotNull
    public abstract kh0.z c0();

    @NotNull
    public abstract kh0.a e();

    @NotNull
    public abstract l f();

    @NotNull
    public abstract kh0.f g();

    @NotNull
    public abstract ph0.a h();

    @NotNull
    public abstract q i();

    @NotNull
    public abstract lh0.a j();

    @NotNull
    public abstract lh0.f k();

    @NotNull
    public abstract lh0.k l();

    @NotNull
    public abstract lh0.p m();

    @Nullable
    public final Object n(@NotNull Continuation<? super CoreDatabase> continuation) {
        return i.g(g1.b(), new b(null), continuation);
    }

    @NotNull
    public abstract v o();

    @NotNull
    public abstract y p();

    @NotNull
    public abstract k2 q();

    @NotNull
    public abstract ph0.f r();

    @NotNull
    public abstract ph0.k s();

    @NotNull
    public abstract l4 t();

    @NotNull
    public abstract q4 u();

    @NotNull
    public abstract oh0.a v();

    @NotNull
    public abstract v4 w();

    @NotNull
    public abstract ph0.p x();

    @NotNull
    public abstract b5 y();

    @NotNull
    public abstract mh0.a z();
}
