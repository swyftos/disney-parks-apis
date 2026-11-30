package fi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormError;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Lfi0/j;", "Lfi0/f;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError$ErrorType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError$ErrorType;)Ljava/lang/String;", "Lri0/a;", "obj", "", "o", "(Lri0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseFormError", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseFormError", "d", "__updateAdapterOfDatabaseFormError", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends f {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<ri0.a> __insertAdapterOfDatabaseFormError;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.room.h<ri0.a> __deleteAdapterOfDatabaseFormError;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<ri0.a> __updateAdapterOfDatabaseFormError;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"fi0/j$a", "Landroidx/room/j;", "Lri0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lri0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<ri0.a> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, ri0.a entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getParentEntryId());
            statement.S0(2, j.this.m(entity.getErrorType()));
            statement.S0(3, entity.getErrorMessage());
            String errorCode = entity.getErrorCode();
            if (errorCode == null) {
                statement.p(4);
            } else {
                statement.S0(4, errorCode);
            }
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseFormError` (`parentEntryId`,`errorType`,`errorMessage`,`errorCode`) VALUES (?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"fi0/j$b", "Landroidx/room/h;", "Lri0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lri0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<ri0.a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, ri0.a entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseFormError` WHERE `parentEntryId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"fi0/j$c", "Landroidx/room/h;", "Lri0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lri0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<ri0.a> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, ri0.a entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getParentEntryId());
            statement.S0(2, j.this.m(entity.getErrorType()));
            statement.S0(3, entity.getErrorMessage());
            String errorCode = entity.getErrorCode();
            if (errorCode == null) {
                statement.p(4);
            } else {
                statement.S0(4, errorCode);
            }
            statement.S0(5, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseFormError` SET `parentEntryId` = ?,`errorType` = ?,`errorMessage` = ?,`errorCode` = ? WHERE `parentEntryId` = ?";
        }
    }

    /* JADX INFO: renamed from: fi0.j$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lfi0/j$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FormError.ErrorType.values().length];
            try {
                iArr[FormError.ErrorType.InvalidFormResponse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FormError.ErrorType.FormRequestExpired.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FormError.ErrorType.ApiResultErrorCode.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FormError.ErrorType.InternalServerError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public j(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseFormError = new a();
        this.__deleteAdapterOfDatabaseFormError = new b();
        this.__updateAdapterOfDatabaseFormError = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(FormError.ErrorType _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "InvalidFormResponse";
        }
        if (i == 2) {
            return "FormRequestExpired";
        }
        if (i == 3) {
            return "ApiResultErrorCode";
        }
        if (i == 4) {
            return "InternalServerError";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(j jVar, ri0.a aVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfDatabaseFormError.insertAndReturnId(bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(j jVar, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfDatabaseFormError.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(j jVar, ri0.a aVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__updateAdapterOfDatabaseFormError.handle(bVar, aVar);
    }

    @Override // ai0.j
    public Object a(final List<ri0.a> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: fi0.i
            public final Object invoke(Object obj) {
                return j.q(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Object b(final ri0.a aVar, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: fi0.g
            public final Object invoke(Object obj) {
                return Long.valueOf(j.p(this.a, aVar, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object c(final ri0.a aVar, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: fi0.h
            public final Object invoke(Object obj) {
                return Integer.valueOf(j.s(this.a, aVar, (j9.b) obj));
            }
        }, continuation);
    }
}
