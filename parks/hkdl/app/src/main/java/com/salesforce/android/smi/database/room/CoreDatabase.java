package com.salesforce.android.smi.database.room;

import ai0.a5;
import ai0.d6;
import ai0.f5;
import ai0.i6;
import ai0.j2;
import ai0.k4;
import ai0.k5;
import ai0.n6;
import ai0.p4;
import ai0.s5;
import ai0.s6;
import ai0.u4;
import ai0.x5;
import ai0.x6;
import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import b9.b;
import com.salesforce.android.smi.database.room.CoreDatabase;
import ei0.a;
import ei0.f;
import ei0.k;
import fi0.o0;
import fi0.p;
import gi0.e0;
import gi0.j0;
import gi0.u;
import gi0.z;
import hi0.d;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import yh0.v1;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000 \u009a\u00012\u00020\u0001:\u0002\u009a\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H&¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H&¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H&¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH&¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH&¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH&¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH&¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH&¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH&¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH&¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H&¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H&¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH&¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH&¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH&¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH&¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH&¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH&¢\u0006\u0004\bq\u0010rJ\u000f\u0010t\u001a\u00020sH&¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH&¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH&¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u00020|H&¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH&¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0083\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H&¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H&¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H&¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0092\u0001\u001a\u00030\u0091\u0001H&¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0013\u0010\u0095\u0001\u001a\u00030\u0094\u0001H&¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0013\u0010\u0098\u0001\u001a\u00030\u0097\u0001H&¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lai0/u4;", "v", "()Lai0/u4;", "Lai0/k5;", "N", "()Lai0/k5;", "Lai0/s5;", "Q", "()Lai0/s5;", "Lai0/u;", "n", "()Lai0/u;", "Lai0/x5;", "R", "()Lai0/x5;", "Lai0/p;", "i", "()Lai0/p;", "Lai0/x;", "o", "()Lai0/x;", "Lai0/j2;", "p", "()Lai0/j2;", "Lai0/f5;", "M", "()Lai0/f5;", "Lai0/a5;", "x", "()Lai0/a5;", "Lai0/d6;", "T", "()Lai0/d6;", "Lai0/i6;", "U", "()Lai0/i6;", "Lai0/n6;", "W", "()Lai0/n6;", "Lai0/s6;", "Y", "()Lai0/s6;", "Lbi0/a;", "e", "()Lbi0/a;", "Lbi0/u;", "S", "()Lbi0/u;", "Lbi0/p;", "P", "()Lbi0/p;", "Lbi0/f;", "g", "()Lbi0/f;", "Lbi0/k;", "L", "()Lbi0/k;", "Lbi0/z;", "b0", "()Lbi0/z;", "Lai0/k4;", "s", "()Lai0/k4;", "Lai0/p4;", "t", "()Lai0/p4;", "Lai0/x6;", "a0", "()Lai0/x6;", "Lfi0/p;", "F", "()Lfi0/p;", "Lfi0/j0;", "X", "()Lfi0/j0;", "Lfi0/e0;", "V", "()Lfi0/e0;", "Lfi0/a;", "u", "()Lfi0/a;", "Lfi0/o0;", "Z", "()Lfi0/o0;", "Lfi0/z;", "J", "()Lfi0/z;", "Lfi0/f;", "D", "()Lfi0/f;", "Lfi0/u;", "I", "()Lfi0/u;", "Lfi0/k;", "E", "()Lfi0/k;", "Lci0/a;", "j", "()Lci0/a;", "Lci0/p;", "m", "()Lci0/p;", "Lci0/f;", "k", "()Lci0/f;", "Lci0/k;", "l", "()Lci0/k;", "Lei0/f;", "B", "()Lei0/f;", "Lei0/a;", "A", "()Lei0/a;", "Lei0/k;", "C", "()Lei0/k;", "Ldi0/f;", "z", "()Ldi0/f;", "Ldi0/a;", "y", "()Ldi0/a;", "Lai0/k;", "f", "()Lai0/k;", "Lgi0/k;", "r", "()Lgi0/k;", "Lgi0/f;", "q", "()Lgi0/f;", "Lgi0/p;", "w", "()Lgi0/p;", "Lgi0/j0;", "O", "()Lgi0/j0;", "Lgi0/u;", "G", "()Lgi0/u;", "Lgi0/z;", "H", "()Lgi0/z;", "Lgi0/a;", "h", "()Lgi0/a;", "Lgi0/e0;", "K", "()Lgi0/e0;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CoreDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.salesforce.android.smi.database.room.CoreDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/database/room/CoreDatabase$a;", "Lyh0/v1;", "Lcom/salesforce/android/smi/database/room/CoreDatabase;", "<init>", "()V", "", "DATABASE_VERSION", "I", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends v1<CoreDatabase> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CoreDatabase q(Context context, String str, SupportOpenHelperFactory supportOpenHelperFactory) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "dbName");
            Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportFactory");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            f0.a aVarG = x.a(applicationContext, CoreDatabase.class, str).h(supportOpenHelperFactory).g(true);
            b[] allMigrations = d.INSTANCE.h(context).getAllMigrations();
            return (CoreDatabase) aVarG.b((b[]) Arrays.copyOf(allMigrations, allMigrations.length)).d();
        }

        private Companion() {
            super(null, new Function3() { // from class: yh0.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CoreDatabase.Companion.q((Context) obj, (String) obj2, (SupportOpenHelperFactory) obj3);
                }
            }, 14);
        }
    }

    public abstract a A();

    public abstract f B();

    public abstract k C();

    public abstract fi0.f D();

    public abstract fi0.k E();

    public abstract p F();

    public abstract u G();

    public abstract z H();

    public abstract fi0.u I();

    public abstract fi0.z J();

    public abstract e0 K();

    public abstract bi0.k L();

    public abstract f5 M();

    public abstract k5 N();

    public abstract j0 O();

    public abstract bi0.p P();

    public abstract s5 Q();

    public abstract x5 R();

    public abstract bi0.u S();

    public abstract d6 T();

    public abstract i6 U();

    public abstract fi0.e0 V();

    public abstract n6 W();

    public abstract fi0.j0 X();

    public abstract s6 Y();

    public abstract o0 Z();

    public abstract x6 a0();

    public abstract bi0.z b0();

    public abstract bi0.a e();

    public abstract ai0.k f();

    public abstract bi0.f g();

    public abstract gi0.a h();

    public abstract ai0.p i();

    public abstract ci0.a j();

    public abstract ci0.f k();

    public abstract ci0.k l();

    public abstract ci0.p m();

    public abstract ai0.u n();

    public abstract ai0.x o();

    public abstract j2 p();

    public abstract gi0.f q();

    public abstract gi0.k r();

    public abstract k4 s();

    public abstract p4 t();

    public abstract fi0.a u();

    public abstract u4 v();

    public abstract gi0.p w();

    public abstract a5 x();

    public abstract di0.a y();

    public abstract di0.f z();
}
