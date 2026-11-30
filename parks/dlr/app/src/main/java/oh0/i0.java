package oh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Loh0/i0;", "Loh0/e0;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;)Ljava/lang/String;", "Lzh0/d$b;", "obj", "", "o", "(Lzh0/d$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseSelectInput", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseSelectInput", "d", "__updateAdapterOfDatabaseSelectInput", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i0 extends e0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<zh0.d.DatabaseSelectInput> __insertAdapterOfDatabaseSelectInput;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<zh0.d.DatabaseSelectInput> __deleteAdapterOfDatabaseSelectInput;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<zh0.d.DatabaseSelectInput> __updateAdapterOfDatabaseSelectInput;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"oh0/i0$a", "Landroidx/room/j;", "Lzh0/d$b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lzh0/d$b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectInputDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectInputDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/content/component/form/SelectInputDao_Impl$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
    public static final class a extends androidx.room.j<zh0.d.DatabaseSelectInput> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, zh0.d.DatabaseSelectInput entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.U0(2, entity.getId());
            statement.U0(3, entity.getLabel());
            String hintText = entity.getHintText();
            if (hintText == null) {
                statement.h(4);
            } else {
                statement.U0(4, hintText);
            }
            Boolean required = entity.getRequired();
            Integer numValueOf = required != null ? Integer.valueOf(required.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(5);
            } else {
                statement.f(5, numValueOf.intValue());
            }
            statement.f(6, entity.getMultipleSelection() ? 1L : 0L);
            Integer selectedOptionIndex = entity.getSelectedOptionIndex();
            if (selectedOptionIndex == null) {
                statement.h(7);
            } else {
                statement.f(7, selectedOptionIndex.intValue());
            }
            statement.U0(8, i0.this.m(entity.getInputType()));
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseSelectInput` (`parentSectionId`,`id`,`label`,`hintText`,`required`,`multipleSelection`,`selectedOptionIndex`,`inputType`) VALUES (?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"oh0/i0$b", "Landroidx/room/h;", "Lzh0/d$b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lzh0/d$b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<zh0.d.DatabaseSelectInput> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, zh0.d.DatabaseSelectInput entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.f(2, entity.getParentSectionId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseSelectInput` WHERE `id` = ? AND `parentSectionId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"oh0/i0$c", "Landroidx/room/h;", "Lzh0/d$b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lzh0/d$b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectInputDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectInputDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/content/component/form/SelectInputDao_Impl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
    public static final class c extends androidx.room.h<zh0.d.DatabaseSelectInput> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, zh0.d.DatabaseSelectInput entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.U0(2, entity.getId());
            statement.U0(3, entity.getLabel());
            String hintText = entity.getHintText();
            if (hintText == null) {
                statement.h(4);
            } else {
                statement.U0(4, hintText);
            }
            Boolean required = entity.getRequired();
            Integer numValueOf = required != null ? Integer.valueOf(required.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(5);
            } else {
                statement.f(5, numValueOf.intValue());
            }
            statement.f(6, entity.getMultipleSelection() ? 1L : 0L);
            Integer selectedOptionIndex = entity.getSelectedOptionIndex();
            if (selectedOptionIndex == null) {
                statement.h(7);
            } else {
                statement.f(7, selectedOptionIndex.intValue());
            }
            statement.U0(8, i0.this.m(entity.getInputType()));
            statement.U0(9, entity.getId());
            statement.f(10, entity.getParentSectionId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseSelectInput` SET `parentSectionId` = ?,`id` = ?,`label` = ?,`hintText` = ?,`required` = ?,`multipleSelection` = ?,`selectedOptionIndex` = ?,`inputType` = ? WHERE `id` = ? AND `parentSectionId` = ?";
        }
    }

    /* JADX INFO: renamed from: oh0.i0$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Loh0/i0$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

        static {
            int[] iArr = new int[Input.InputType.values().length];
            try {
                iArr[Input.InputType.SelectInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Input.InputType.OptionPickerInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Input.InputType.DatePickerInput.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Input.InputType.TextInput.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public i0(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseSelectInput = new a();
        this.__deleteAdapterOfDatabaseSelectInput = new b();
        this.__updateAdapterOfDatabaseSelectInput = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(Input.InputType _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "SelectInput";
        }
        if (i == 2) {
            return "OptionPickerInput";
        }
        if (i == 3) {
            return "DatePickerInput";
        }
        if (i == 4) {
            return "TextInput";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(i0 i0Var, zh0.d.DatabaseSelectInput databaseSelectInput, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return i0Var.__insertAdapterOfDatabaseSelectInput.insertAndReturnId(bVar, databaseSelectInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(i0 i0Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return i0Var.__insertAdapterOfDatabaseSelectInput.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(i0 i0Var, zh0.d.DatabaseSelectInput databaseSelectInput, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return i0Var.__updateAdapterOfDatabaseSelectInput.handle(bVar, databaseSelectInput);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<zh0.d.DatabaseSelectInput> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: oh0.h0
            public final Object invoke(Object obj) {
                return i0.q(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final zh0.d.DatabaseSelectInput databaseSelectInput, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: oh0.g0
            public final Object invoke(Object obj) {
                return Long.valueOf(i0.p(this.a, databaseSelectInput, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final zh0.d.DatabaseSelectInput databaseSelectInput, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: oh0.f0
            public final Object invoke(Object obj) {
                return Integer.valueOf(i0.s(this.a, databaseSelectInput, (q9.b) obj));
            }
        }, continuation);
    }
}
