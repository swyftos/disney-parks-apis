package com.salesforce.android.smi.database.room;

import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import com.salesforce.android.smi.database.room.AuthorizationDatabase;
import hh0.v1;
import jh0.c;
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

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Ljh0/c;", "e", "()Ljh0/c;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AuthorizationDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.salesforce.android.smi.database.room.AuthorizationDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/database/room/AuthorizationDatabase$a;", "Lhh0/v1;", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "<init>", "()V", "", "DATABASE_VERSION", "I", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends v1<AuthorizationDatabase> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AuthorizationDatabase s(Context context, String str, SupportOpenHelperFactory supportOpenHelperFactory) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "dbName");
            Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportFactory");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return (AuthorizationDatabase) x.a(applicationContext, AuthorizationDatabase.class, str).i(supportOpenHelperFactory).h(true).e();
        }

        private Companion() {
            super("auth", new Function3() { // from class: hh0.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AuthorizationDatabase.Companion.s((Context) obj, (String) obj2, (SupportOpenHelperFactory) obj3);
                }
            }, 1);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.AuthorizationDatabase$clear$2", f = "AuthorizationDatabase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super AuthorizationDatabase>, Object> {
        int o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthorizationDatabase.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthorizationDatabase authorizationDatabase = AuthorizationDatabase.this;
            authorizationDatabase.clearAllTables();
            return authorizationDatabase;
        }

        public final Object invoke(p0 p0Var, Continuation<? super AuthorizationDatabase> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public abstract c e();

    @Nullable
    public final Object f(@NotNull Continuation<? super AuthorizationDatabase> continuation) {
        return i.g(g1.b(), new b(null), continuation);
    }
}
