package e9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001ah\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022*\b\u0002\u0010\b\u001a$\u0012\u0018\u0012\u00168\u0000¢\u0006\u0002\b\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\f\u001al\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022,\b\u0002\u0010\r\u001a&\u0012\u0018\u0012\u00168\u0000¢\u0006\u0002\b\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Le9/b;", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", "name", "item", "key", ResidentOffersDataFactory.EMPTY_STRING, "index", "b", "(Le9/b;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "contentType", "a", "paging-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: e9.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", ResidentOffersDataFactory.EMPTY_STRING, "index", "a", "(I)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class C0190a extends Lambda implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> l;
        final /* synthetic */ e9.b<T> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0190a(Function1<T, ? extends Object> function1, e9.b<T> bVar) {
            super(1);
            this.l = function1;
            this.p = bVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Nullable
        public final Object a(int i) {
            if (this.l == 0) {
                return null;
            }
            Object objJ = this.p.j(i);
            return objJ == null ? d.a : this.l.invoke(objJ);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", ResidentOffersDataFactory.EMPTY_STRING, "index", "a", "(I)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> l;
        final /* synthetic */ e9.b<T> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1<T, ? extends Object> function1, e9.b<T> bVar) {
            super(1);
            this.l = function1;
            this.p = bVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @NotNull
        public final Object a(int i) {
            Object objJ;
            if (this.l != 0 && (objJ = this.p.j(i)) != null) {
                return this.l.invoke(objJ);
            }
            return androidx.paging.compose.a.a(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @NotNull
    public static final <T> Function1<Integer, Object> a(@NotNull e9.b<T> bVar, @Nullable Function1<T, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return new C0190a(function1, bVar);
    }

    @NotNull
    public static final <T> Function1<Integer, Object> b(@NotNull e9.b<T> bVar, @Nullable Function1<T, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return new b(function1, bVar);
    }
}
