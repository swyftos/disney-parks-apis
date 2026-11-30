package p006j0;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.m0;
import p008k1.n0;
import s1.v;
import u1.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\u0018R\u00020\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"Lj0/u;", "", "Lu1/k;", "saveableStateHolder", "Lkotlin/Function0;", "Lj0/x;", "itemProvider", "<init>", "(Lu1/k;Lkotlin/jvm/functions/Function0;)V", "key", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "index", "contentType", "", "b", "(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;", "a", "Lu1/k;", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "Landroidx/collection/t0;", "Lj0/u$a;", "Landroidx/collection/t0;", "lambdasCache", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k saveableStateHolder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function0<x> itemProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, a> lambdasCache = g1.c();

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u001a"}, d2 = {"Lj0/u$a;", "", "", "index", "key", "contentType", "<init>", "(Lj0/u;ILjava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "", "c", "()Lkotlin/jvm/functions/Function2;", "a", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "b", "e", "value", "I", "f", "()I", "d", "Lkotlin/jvm/functions/Function2;", "_content", "content", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutItemContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Object key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Object contentType;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int index;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private Function2<? super Composer, ? super Integer, Unit> _content;

        /* JADX INFO: renamed from: j0.u$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLazyLayoutItemContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,130:1\n1282#2,6:131\n66#3,5:137\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1\n*L\n102#1:131,6\n103#1:137,5\n*E\n"})
        static final class C0227a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u f17518a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f17519b;

            /* JADX INFO: renamed from: j0.u$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"j0/u$a$a$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1\n*L\n1#1,69:1\n106#2,2:70\n*E\n"})
            public static final class C0228a implements m0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ a f17520a;

                public C0228a(a aVar) {
                    this.f17520a = aVar;
                }

                @Override // p008k1.m0
                public void dispose() {
                    this.f17520a._content = null;
                }
            }

            C0227a(u uVar, a aVar) {
                this.f17518a = uVar;
                this.f17519b = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final m0 c(a aVar, n0 n0Var) {
                return new C0228a(aVar);
            }

            public final void b(Composer composer, int i6) {
                Composer composer2;
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(818252804, i6, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:85)");
                }
                x xVar = (x) this.f17518a.d().invoke();
                int index = this.f17519b.getIndex();
                if ((index >= xVar.getItemCount() || !Intrinsics.areEqual(xVar.c(index), this.f17519b.getKey())) && (index = xVar.b(this.f17519b.getKey())) != -1) {
                    this.f17519b.index = index;
                }
                int i7 = index;
                if (i7 != -1) {
                    composer.v(-1664741271);
                    composer2 = composer;
                    w.b(xVar, v1.a(this.f17518a.saveableStateHolder), i7, v1.a(this.f17519b.getKey()), composer2, 0);
                    composer2.t();
                } else {
                    composer2 = composer;
                    composer2.v(-1664505826);
                    composer2.t();
                }
                Object key = this.f17519b.getKey();
                boolean zR = composer2.R(this.f17519b);
                final a aVar = this.f17519b;
                Object objO = composer2.O();
                if (zR || objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: j0.t
                        public final Object invoke(Object obj) {
                            return u.a.C0227a.c(aVar, (n0) obj);
                        }
                    };
                    composer2.I(objO);
                }
                p008k1.Function0.c(key, (Function1) objO, composer2, 0);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                b((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public a(int i6, Object obj, Object obj2) {
            this.key = obj;
            this.contentType = obj2;
            this.index = i6;
        }

        private final Function2<Composer, Integer, Unit> c() {
            return v.c(818252804, true, new C0227a(u.this, this));
        }

        public final Function2<Composer, Integer, Unit> d() {
            Function2 function2 = this._content;
            if (function2 != null) {
                return function2;
            }
            Function2<Composer, Integer, Unit> function2C = c();
            this._content = function2C;
            return function2C;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Object getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Object getKey() {
            return this.key;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u(k kVar, Function0<? extends x> function0) {
        this.saveableStateHolder = kVar;
        this.itemProvider = function0;
    }

    public final Function2<Composer, Integer, Unit> b(int index, Object key, Object contentType) {
        a aVarE = this.lambdasCache.e(key);
        if (aVarE != null && aVarE.getIndex() == index && Intrinsics.areEqual(aVarE.getContentType(), contentType)) {
            return aVarE.d();
        }
        a aVar = new a(index, key, contentType);
        this.lambdasCache.x(key, aVar);
        return aVar.d();
    }

    public final Object c(Object key) {
        if (key == null) {
            return null;
        }
        a aVarE = this.lambdasCache.e(key);
        if (aVarE != null) {
            return aVarE.getContentType();
        }
        x xVar = (x) this.itemProvider.invoke();
        int iB = xVar.b(key);
        if (iB != -1) {
            return xVar.e(iB);
        }
        return null;
    }

    public final Function0<x> d() {
        return this.itemProvider;
    }
}
