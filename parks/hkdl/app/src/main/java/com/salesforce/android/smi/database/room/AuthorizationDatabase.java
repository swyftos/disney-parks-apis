package com.salesforce.android.smi.database.room;

import ai0.c;
import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import com.salesforce.android.smi.database.room.AuthorizationDatabase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import yh0.v1;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lai0/c;", "e", "()Lai0/c;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AuthorizationDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.salesforce.android.smi.database.room.AuthorizationDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/database/room/AuthorizationDatabase$a;", "Lyh0/v1;", "Lcom/salesforce/android/smi/database/room/AuthorizationDatabase;", "<init>", "()V", "", "DATABASE_VERSION", "I", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends v1<AuthorizationDatabase> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AuthorizationDatabase q(Context context, String str, SupportOpenHelperFactory supportOpenHelperFactory) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "dbName");
            Intrinsics.checkNotNullParameter(supportOpenHelperFactory, "supportFactory");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return (AuthorizationDatabase) x.a(applicationContext, AuthorizationDatabase.class, str).h(supportOpenHelperFactory).g(true).d();
        }

        private Companion() {
            super("auth", new Function3() { // from class: yh0.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AuthorizationDatabase.Companion.q((Context) obj, (String) obj2, (SupportOpenHelperFactory) obj3);
                }
            }, 1);
        }
    }

    public abstract c e();
}
