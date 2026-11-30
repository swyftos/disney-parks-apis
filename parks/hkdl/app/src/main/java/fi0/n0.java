package fi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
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

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Lfi0/n0;", "Lfi0/j0;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;)Ljava/lang/String;", "Lqi0/i;", "obj", "", "o", "(Lqi0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseSingleInputSection", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseSingleInputSection", "d", "__updateAdapterOfDatabaseSingleInputSection", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n0 extends j0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<qi0.i> __insertAdapterOfDatabaseSingleInputSection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.room.h<qi0.i> __deleteAdapterOfDatabaseSingleInputSection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<qi0.i> __updateAdapterOfDatabaseSingleInputSection;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"fi0/n0$a", "Landroidx/room/j;", "Lqi0/i;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lqi0/i;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSingleInputSectionDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleInputSectionDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/content/component/form/SingleInputSectionDao_Impl$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
    public static final class a extends androidx.room.j<qi0.i> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, qi0.i entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getParentEntryId());
            String nextSectionInputId = entity.getNextSectionInputId();
            if (nextSectionInputId == null) {
                statement.p(2);
            } else {
                statement.S0(2, nextSectionInputId);
            }
            Boolean submitForm = entity.getSubmitForm();
            Integer numValueOf = submitForm != null ? Integer.valueOf(submitForm.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.p(3);
            } else {
                statement.d(3, numValueOf.intValue());
            }
            statement.S0(4, n0.this.m(entity.getSectionType()));
            statement.d(5, entity.getId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseSingleInputSection` (`parentEntryId`,`nextSectionInputId`,`submitForm`,`sectionType`,`id`) VALUES (?,?,?,?,nullif(?, 0))";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"fi0/n0$b", "Landroidx/room/h;", "Lqi0/i;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lqi0/i;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<qi0.i> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, qi0.i entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseSingleInputSection` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"fi0/n0$c", "Landroidx/room/h;", "Lqi0/i;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lqi0/i;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSingleInputSectionDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleInputSectionDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/content/component/form/SingleInputSectionDao_Impl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
    public static final class c extends androidx.room.h<qi0.i> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, qi0.i entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getParentEntryId());
            String nextSectionInputId = entity.getNextSectionInputId();
            if (nextSectionInputId == null) {
                statement.p(2);
            } else {
                statement.S0(2, nextSectionInputId);
            }
            Boolean submitForm = entity.getSubmitForm();
            Integer numValueOf = submitForm != null ? Integer.valueOf(submitForm.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.p(3);
            } else {
                statement.d(3, numValueOf.intValue());
            }
            statement.S0(4, n0.this.m(entity.getSectionType()));
            statement.d(5, entity.getId());
            statement.d(6, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseSingleInputSection` SET `parentEntryId` = ?,`nextSectionInputId` = ?,`submitForm` = ?,`sectionType` = ?,`id` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: fi0.n0$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lfi0/n0$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
            int[] iArr = new int[InputSection.SectionType.values().length];
            try {
                iArr[InputSection.SectionType.SingleInputSection.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public n0(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseSingleInputSection = new a();
        this.__deleteAdapterOfDatabaseSingleInputSection = new b();
        this.__updateAdapterOfDatabaseSingleInputSection = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(InputSection.SectionType _value) throws NoWhenBranchMatchedException {
        if (e.a[_value.ordinal()] == 1) {
            return "SingleInputSection";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(n0 n0Var, qi0.i iVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return n0Var.__insertAdapterOfDatabaseSingleInputSection.insertAndReturnId(bVar, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(n0 n0Var, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return n0Var.__insertAdapterOfDatabaseSingleInputSection.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(n0 n0Var, qi0.i iVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return n0Var.__updateAdapterOfDatabaseSingleInputSection.handle(bVar, iVar);
    }

    @Override // ai0.j
    public Object a(final List<qi0.i> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: fi0.m0
            public final Object invoke(Object obj) {
                return n0.q(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Object b(final qi0.i iVar, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: fi0.k0
            public final Object invoke(Object obj) {
                return Long.valueOf(n0.p(this.a, iVar, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object c(final qi0.i iVar, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: fi0.l0
            public final Object invoke(Object obj) {
                return Integer.valueOf(n0.s(this.a, iVar, (j9.b) obj));
            }
        }, continuation);
    }
}
