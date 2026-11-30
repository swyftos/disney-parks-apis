package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.v1;
import oc0.d0;
import oc0.g;
import oc0.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Loc0/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
@SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt\n*L\n1#1,158:1\n152#2,6:159\n152#2,6:165\n152#2,6:171\n152#2,6:177\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n*L\n143#1:159,6\n144#1:165,6\n145#1:171,6\n146#1:177,6\n*E\n"})
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Loc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Loc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class a<T> implements g {
        public static final a<T> a = new a<>();

        @Override // oc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(oc0.d dVar) {
            Object objE = dVar.e(d0.a(nc0.a.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Loc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Loc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class b<T> implements g {
        public static final b<T> a = new b<>();

        @Override // oc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(oc0.d dVar) {
            Object objE = dVar.e(d0.a(nc0.c.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Loc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Loc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class c<T> implements g {
        public static final c<T> a = new c<>();

        @Override // oc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(oc0.d dVar) {
            Object objE = dVar.e(d0.a(nc0.b.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Loc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Loc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class d<T> implements g {
        public static final d<T> a = new d<>();

        @Override // oc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(oc0.d dVar) {
            Object objE = dVar.e(d0.a(nc0.d.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objE);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<oc0.c<?>> getComponents() {
        oc0.c cVarD = oc0.c.e(d0.a(nc0.a.class, l0.class)).b(q.k(d0.a(nc0.a.class, Executor.class))).e(a.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        oc0.c cVarD2 = oc0.c.e(d0.a(nc0.c.class, l0.class)).b(q.k(d0.a(nc0.c.class, Executor.class))).e(b.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        oc0.c cVarD3 = oc0.c.e(d0.a(nc0.b.class, l0.class)).b(q.k(d0.a(nc0.b.class, Executor.class))).e(c.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        oc0.c cVarD4 = oc0.c.e(d0.a(nc0.d.class, l0.class)).b(q.k(d0.a(nc0.d.class, Executor.class))).e(d.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return CollectionsKt.listOf(new oc0.c[]{cVarD, cVarD2, cVarD3, cVarD4});
    }
}
