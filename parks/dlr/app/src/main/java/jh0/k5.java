package jh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.MessageReason;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006$"}, d2 = {"Ljh0/k5;", "Ljh0/g5;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "n", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;)Ljava/lang/String;", "Luh0/c;", "obj", "", "q", "(Luh0/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "t", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseMessage", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseMessage", "d", "__updateAdapterOfDatabaseMessage", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/MessageDao_Impl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
public final class k5 extends g5 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<uh0.c> __insertAdapterOfDatabaseMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<uh0.c> __deleteAdapterOfDatabaseMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<uh0.c> __updateAdapterOfDatabaseMessage;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/k5$a", "Landroidx/room/j;", "Luh0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Luh0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessageDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/MessageDao_Impl$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
    public static final class a extends androidx.room.j<uh0.c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, uh0.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getEntryId());
            statement.U0(2, k5.this.m(entity.getMessageType()));
            statement.U0(3, ih0.c.b(entity.getFormatType()));
            String text = entity.getText();
            if (text == null) {
                statement.h(4);
            } else {
                statement.U0(4, text);
            }
            String inReplyToMessageId = entity.getInReplyToMessageId();
            if (inReplyToMessageId == null) {
                statement.h(5);
            } else {
                statement.U0(5, inReplyToMessageId);
            }
            MessageReason messageReason = entity.getMessageReason();
            if (messageReason == null) {
                statement.h(6);
            } else {
                statement.U0(6, k5.this.n(messageReason));
            }
            statement.U0(7, entity.getIdentifier());
            Boolean wasRevised = entity.getWasRevised();
            Integer numValueOf = wasRevised != null ? Integer.valueOf(wasRevised.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(8);
            } else {
                statement.f(8, numValueOf.intValue());
            }
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseMessage` (`entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason`,`identifier`,`wasRevised`) VALUES (?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/k5$b", "Landroidx/room/h;", "Luh0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Luh0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<uh0.c> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, uh0.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getEntryId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseMessage` WHERE `entryId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/k5$c", "Landroidx/room/h;", "Luh0/c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Luh0/c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessageDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/MessageDao_Impl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
    public static final class c extends androidx.room.h<uh0.c> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, uh0.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getEntryId());
            statement.U0(2, k5.this.m(entity.getMessageType()));
            statement.U0(3, ih0.c.b(entity.getFormatType()));
            String text = entity.getText();
            if (text == null) {
                statement.h(4);
            } else {
                statement.U0(4, text);
            }
            String inReplyToMessageId = entity.getInReplyToMessageId();
            if (inReplyToMessageId == null) {
                statement.h(5);
            } else {
                statement.U0(5, inReplyToMessageId);
            }
            MessageReason messageReason = entity.getMessageReason();
            if (messageReason == null) {
                statement.h(6);
            } else {
                statement.U0(6, k5.this.n(messageReason));
            }
            statement.U0(7, entity.getIdentifier());
            Boolean wasRevised = entity.getWasRevised();
            Integer numValueOf = wasRevised != null ? Integer.valueOf(wasRevised.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(8);
            } else {
                statement.f(8, numValueOf.intValue());
            }
            statement.U0(9, entity.getEntryId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseMessage` SET `entryId` = ?,`messageType` = ?,`formatType` = ?,`text` = ?,`inReplyToMessageId` = ?,`messageReason` = ?,`identifier` = ?,`wasRevised` = ? WHERE `entryId` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.k5$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/k5$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Message.ConversationEntryMessageType.values().length];
            try {
                iArr[Message.ConversationEntryMessageType.StaticContentMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Message.ConversationEntryMessageType.ChoicesMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Message.ConversationEntryMessageType.ChoicesResponseMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Message.ConversationEntryMessageType.FormMessage.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Message.ConversationEntryMessageType.FormResponseMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Message.ConversationEntryMessageType.StreamingToken.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[MessageReason.values().length];
            try {
                iArr2[MessageReason.AutomatedResponse.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MessageReason.Consent.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    public k5(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseMessage = new a();
        this.__deleteAdapterOfDatabaseMessage = new b();
        this.__updateAdapterOfDatabaseMessage = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(Message.ConversationEntryMessageType _value) throws NoWhenBranchMatchedException {
        switch (e.a[_value.ordinal()]) {
            case 1:
                return "StaticContentMessage";
            case 2:
                return "ChoicesMessage";
            case 3:
                return "ChoicesResponseMessage";
            case 4:
                return "FormMessage";
            case 5:
                return "FormResponseMessage";
            case 6:
                return "StreamingToken";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String n(MessageReason _value) throws NoWhenBranchMatchedException {
        int i = e.b[_value.ordinal()];
        if (i == 1) {
            return "AutomatedResponse";
        }
        if (i == 2) {
            return "Consent";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(k5 k5Var, uh0.c cVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return k5Var.__insertAdapterOfDatabaseMessage.insertAndReturnId(bVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(k5 k5Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return k5Var.__insertAdapterOfDatabaseMessage.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(k5 k5Var, uh0.c cVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return k5Var.__updateAdapterOfDatabaseMessage.handle(bVar, cVar);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<uh0.c> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.j5
            public final Object invoke(Object obj) {
                return k5.s(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final uh0.c cVar, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.h5
            public final Object invoke(Object obj) {
                return Long.valueOf(k5.r(this.a, cVar, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final uh0.c cVar, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.i5
            public final Object invoke(Object obj) {
                return Integer.valueOf(k5.u(this.a, cVar, (q9.b) obj));
            }
        }, continuation);
    }
}
