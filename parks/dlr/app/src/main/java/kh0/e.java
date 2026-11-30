package kh0;

import androidx.room.f0;
import bi0.DatabaseAttachmentUploadResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResultType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vh0.DatabaseAttachment;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Lkh0/e;", "Lkh0/a;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;)Ljava/lang/String;", "Lvh0/a;", "obj", "", "o", "(Lvh0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseAttachment", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseAttachment", "d", "__updateAdapterOfDatabaseAttachment", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e extends kh0.a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseAttachment> __insertAdapterOfDatabaseAttachment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseAttachment> __deleteAdapterOfDatabaseAttachment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseAttachment> __updateAdapterOfDatabaseAttachment;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"kh0/e$a", "Landroidx/room/j;", "Lvh0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lvh0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseAttachment> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseAttachment entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getName());
            statement.U0(3, entity.getMimeType());
            String url = entity.getUrl();
            if (url == null) {
                statement.h(4);
            } else {
                statement.U0(4, url);
            }
            statement.U0(5, entity.getParentEntryId());
            DatabaseAttachmentUploadResult attachmentUploadResult = entity.getAttachmentUploadResult();
            if (attachmentUploadResult == null) {
                statement.h(6);
                statement.h(7);
                statement.h(8);
                statement.h(9);
                return;
            }
            statement.U0(6, e.this.m(attachmentUploadResult.getResultType()));
            String referenceId = attachmentUploadResult.getReferenceId();
            if (referenceId == null) {
                statement.h(7);
            } else {
                statement.U0(7, referenceId);
            }
            String errorMessage = attachmentUploadResult.getErrorMessage();
            if (errorMessage == null) {
                statement.h(8);
            } else {
                statement.U0(8, errorMessage);
            }
            String errorType = attachmentUploadResult.getErrorType();
            if (errorType == null) {
                statement.h(9);
            } else {
                statement.U0(9, errorType);
            }
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseAttachment` (`id`,`name`,`mimeType`,`url`,`parentEntryId`,`resultType`,`referenceId`,`errorMessage`,`errorType`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"kh0/e$b", "Landroidx/room/h;", "Lvh0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lvh0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseAttachment> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseAttachment entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseAttachment` WHERE `id` = ? AND `parentEntryId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"kh0/e$c", "Landroidx/room/h;", "Lvh0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lvh0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseAttachment> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseAttachment entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getName());
            statement.U0(3, entity.getMimeType());
            String url = entity.getUrl();
            if (url == null) {
                statement.h(4);
            } else {
                statement.U0(4, url);
            }
            statement.U0(5, entity.getParentEntryId());
            DatabaseAttachmentUploadResult attachmentUploadResult = entity.getAttachmentUploadResult();
            if (attachmentUploadResult != null) {
                statement.U0(6, e.this.m(attachmentUploadResult.getResultType()));
                String referenceId = attachmentUploadResult.getReferenceId();
                if (referenceId == null) {
                    statement.h(7);
                } else {
                    statement.U0(7, referenceId);
                }
                String errorMessage = attachmentUploadResult.getErrorMessage();
                if (errorMessage == null) {
                    statement.h(8);
                } else {
                    statement.U0(8, errorMessage);
                }
                String errorType = attachmentUploadResult.getErrorType();
                if (errorType == null) {
                    statement.h(9);
                } else {
                    statement.U0(9, errorType);
                }
            } else {
                statement.h(6);
                statement.h(7);
                statement.h(8);
                statement.h(9);
            }
            statement.U0(10, entity.getId());
            statement.U0(11, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseAttachment` SET `id` = ?,`name` = ?,`mimeType` = ?,`url` = ?,`parentEntryId` = ?,`resultType` = ?,`referenceId` = ?,`errorMessage` = ?,`errorType` = ? WHERE `id` = ? AND `parentEntryId` = ?";
        }
    }

    /* JADX INFO: renamed from: kh0.e$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkh0/e$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: kh0.e$e, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class C0055e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AttachmentUploadResultType.values().length];
            try {
                iArr[AttachmentUploadResultType.CompletedAttachmentUploadResult.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentUploadResultType.PendingAttachmentUploadResult.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentUploadResultType.ErrorAttachmentUploadResult.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public e(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseAttachment = new a();
        this.__deleteAdapterOfDatabaseAttachment = new b();
        this.__updateAdapterOfDatabaseAttachment = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(AttachmentUploadResultType _value) throws NoWhenBranchMatchedException {
        int i = C0055e.a[_value.ordinal()];
        if (i == 1) {
            return "CompletedAttachmentUploadResult";
        }
        if (i == 2) {
            return "PendingAttachmentUploadResult";
        }
        if (i == 3) {
            return "ErrorAttachmentUploadResult";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(e eVar, DatabaseAttachment databaseAttachment, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return eVar.__insertAdapterOfDatabaseAttachment.insertAndReturnId(bVar, databaseAttachment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(e eVar, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return eVar.__insertAdapterOfDatabaseAttachment.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(e eVar, DatabaseAttachment databaseAttachment, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return eVar.__updateAdapterOfDatabaseAttachment.handle(bVar, databaseAttachment);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseAttachment> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: kh0.d
            public final Object invoke(Object obj) {
                return e.q(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseAttachment databaseAttachment, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: kh0.b
            public final Object invoke(Object obj) {
                return Long.valueOf(e.p(this.a, databaseAttachment, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseAttachment databaseAttachment, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: kh0.c
            public final Object invoke(Object obj) {
                return Integer.valueOf(e.s(this.a, databaseAttachment, (q9.b) obj));
            }
        }, continuation);
    }
}
