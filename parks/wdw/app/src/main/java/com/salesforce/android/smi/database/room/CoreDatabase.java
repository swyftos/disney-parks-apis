package com.salesforce.android.smi.database.room;

import aj0.v1;
import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import cj0.b5;
import cj0.f6;
import cj0.g5;
import cj0.k2;
import cj0.k6;
import cj0.l;
import cj0.l4;
import cj0.l5;
import cj0.p6;
import cj0.q;
import cj0.q4;
import cj0.u5;
import cj0.u6;
import cj0.v;
import cj0.v4;
import cj0.y;
import cj0.z5;
import cj0.z6;
import com.salesforce.android.smi.database.room.CoreDatabase;
import fj0.f;
import gj0.a;
import gj0.k;
import hj0.o0;
import hj0.p;
import ij0.e0;
import ij0.j0;
import ij0.u;
import ij0.z;
import java.util.Arrays;
import jj0.d;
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
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000 \u009c\u00012\u00020\u0001:\u0002\u009c\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H&¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H&¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H&¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH&¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH&¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH&¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH&¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH&¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH&¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH&¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H&¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H&¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH&¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH&¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH&¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH&¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH&¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH&¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020sH&¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH&¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH&¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u00020|H&¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH&¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0083\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H&¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H&¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H&¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0092\u0001\u001a\u00030\u0091\u0001H&¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0013\u0010\u0095\u0001\u001a\u00030\u0094\u0001H&¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0013\u0010\u0098\u0001\u001a\u00030\u0097\u0001H&¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0013\u0010\u009a\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcj0/v4;", "w", "()Lcj0/v4;", "Lcj0/l5;", "O", "()Lcj0/l5;", "Lcj0/u5;", "R", "()Lcj0/u5;", "Lcj0/v;", "o", "()Lcj0/v;", "Lcj0/z5;", "S", "()Lcj0/z5;", "Lcj0/q;", "i", "()Lcj0/q;", "Lcj0/y;", "p", "()Lcj0/y;", "Lcj0/k2;", "q", "()Lcj0/k2;", "Lcj0/g5;", "N", "()Lcj0/g5;", "Lcj0/b5;", "y", "()Lcj0/b5;", "Lcj0/f6;", "U", "()Lcj0/f6;", "Lcj0/k6;", "V", "()Lcj0/k6;", "Lcj0/p6;", "X", "()Lcj0/p6;", "Lcj0/u6;", "Z", "()Lcj0/u6;", "Ldj0/a;", "e", "()Ldj0/a;", "Ldj0/u;", "T", "()Ldj0/u;", "Ldj0/p;", "Q", "()Ldj0/p;", "Ldj0/f;", "g", "()Ldj0/f;", "Ldj0/k;", "M", "()Ldj0/k;", "Ldj0/z;", "c0", "()Ldj0/z;", "Lcj0/l4;", "t", "()Lcj0/l4;", "Lcj0/q4;", "u", "()Lcj0/q4;", "Lcj0/z6;", "b0", "()Lcj0/z6;", "Lhj0/p;", "G", "()Lhj0/p;", "Lhj0/j0;", "Y", "()Lhj0/j0;", "Lhj0/e0;", "W", "()Lhj0/e0;", "Lhj0/a;", "v", "()Lhj0/a;", "Lhj0/o0;", "a0", "()Lhj0/o0;", "Lhj0/z;", "K", "()Lhj0/z;", "Lhj0/f;", "E", "()Lhj0/f;", "Lhj0/u;", "J", "()Lhj0/u;", "Lhj0/k;", "F", "()Lhj0/k;", "Lej0/a;", "j", "()Lej0/a;", "Lej0/p;", "m", "()Lej0/p;", "Lej0/f;", "k", "()Lej0/f;", "Lej0/k;", "l", "()Lej0/k;", "Lgj0/f;", "C", "()Lgj0/f;", "Lgj0/a;", "B", "()Lgj0/a;", "Lgj0/k;", "D", "()Lgj0/k;", "Lfj0/f;", "A", "()Lfj0/f;", "Lfj0/a;", "z", "()Lfj0/a;", "Lcj0/l;", "f", "()Lcj0/l;", "Lij0/k;", "s", "()Lij0/k;", "Lij0/f;", "r", "()Lij0/f;", "Lij0/p;", "x", "()Lij0/p;", "Lij0/j0;", "P", "()Lij0/j0;", "Lij0/u;", "H", "()Lij0/u;", "Lij0/z;", "I", "()Lij0/z;", "Lij0/a;", "h", "()Lij0/a;", "Lij0/e0;", "L", "()Lij0/e0;", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CoreDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.salesforce.android.smi.database.room.CoreDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase$a;", "Laj0/v1;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "<init>", "()V", "", "DATABASE_VERSION", "I", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
            super(null, new Function3() { // from class: aj0.c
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
    public abstract gj0.f C();

    @NotNull
    public abstract k D();

    @NotNull
    public abstract hj0.f E();

    @NotNull
    public abstract hj0.k F();

    @NotNull
    public abstract p G();

    @NotNull
    public abstract u H();

    @NotNull
    public abstract z I();

    @NotNull
    public abstract hj0.u J();

    @NotNull
    public abstract hj0.z K();

    @NotNull
    public abstract e0 L();

    @NotNull
    public abstract dj0.k M();

    @NotNull
    public abstract g5 N();

    @NotNull
    public abstract l5 O();

    @NotNull
    public abstract j0 P();

    @NotNull
    public abstract dj0.p Q();

    @NotNull
    public abstract u5 R();

    @NotNull
    public abstract z5 S();

    @NotNull
    public abstract dj0.u T();

    @NotNull
    public abstract f6 U();

    @NotNull
    public abstract k6 V();

    @NotNull
    public abstract hj0.e0 W();

    @NotNull
    public abstract p6 X();

    @NotNull
    public abstract hj0.j0 Y();

    @NotNull
    public abstract u6 Z();

    @NotNull
    public abstract o0 a0();

    @NotNull
    public abstract z6 b0();

    @NotNull
    public abstract dj0.z c0();

    @NotNull
    public abstract dj0.a e();

    @NotNull
    public abstract l f();

    @NotNull
    public abstract dj0.f g();

    @NotNull
    public abstract ij0.a h();

    @NotNull
    public abstract q i();

    @NotNull
    public abstract ej0.a j();

    @NotNull
    public abstract ej0.f k();

    @NotNull
    public abstract ej0.k l();

    @NotNull
    public abstract ej0.p m();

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
    public abstract ij0.f r();

    @NotNull
    public abstract ij0.k s();

    @NotNull
    public abstract l4 t();

    @NotNull
    public abstract q4 u();

    @NotNull
    public abstract hj0.a v();

    @NotNull
    public abstract v4 w();

    @NotNull
    public abstract ij0.p x();

    @NotNull
    public abstract b5 y();

    @NotNull
    public abstract fj0.a z();
}
