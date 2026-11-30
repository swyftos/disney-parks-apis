package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.protobuf.Field;
import hc0.d0;
import hc0.g;
import hc0.q;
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
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lhc0/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, Field.PACKED_FIELD_NUMBER, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
@SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt\n*L\n1#1,158:1\n152#2,6:159\n152#2,6:165\n152#2,6:171\n152#2,6:177\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n*L\n143#1:159,6\n144#1:165,6\n145#1:171,6\n146#1:177,6\n*E\n"})
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lhc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Lhc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, Field.PACKED_FIELD_NUMBER, o0.UNKNOWN_PREFIX_VALUE})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class a<T> implements g {
        public static final a<T> a = new a<>();

        @Override // hc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(hc0.d dVar) {
            Object objC = dVar.c(d0.a(gc0.a.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objC);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lhc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Lhc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, Field.PACKED_FIELD_NUMBER, o0.UNKNOWN_PREFIX_VALUE})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class b<T> implements g {
        public static final b<T> a = new b<>();

        @Override // hc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(hc0.d dVar) {
            Object objC = dVar.c(d0.a(gc0.c.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objC);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lhc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Lhc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, Field.PACKED_FIELD_NUMBER, o0.UNKNOWN_PREFIX_VALUE})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class c<T> implements g {
        public static final c<T> a = new c<>();

        @Override // hc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(hc0.d dVar) {
            Object objC = dVar.c(d0.a(gc0.b.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objC);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lhc0/d;", "kotlin.jvm.PlatformType", "c", "Lkotlinx/coroutines/l0;", "b", "(Lhc0/d;)Lkotlinx/coroutines/l0;"}, k = 3, mv = {1, Field.PACKED_FIELD_NUMBER, o0.UNKNOWN_PREFIX_VALUE})
    @SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt$coroutineDispatcher$1\n*L\n1#1,158:1\n*E\n"})
    public static final class d<T> implements g {
        public static final d<T> a = new d<>();

        @Override // hc0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l0 a(hc0.d dVar) {
            Object objC = dVar.c(d0.a(gc0.d.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return v1.b((Executor) objC);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc0.c<?>> getComponents() {
        hc0.c cVarD = hc0.c.c(d0.a(gc0.a.class, l0.class)).b(q.j(d0.a(gc0.a.class, Executor.class))).e(a.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        hc0.c cVarD2 = hc0.c.c(d0.a(gc0.c.class, l0.class)).b(q.j(d0.a(gc0.c.class, Executor.class))).e(b.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        hc0.c cVarD3 = hc0.c.c(d0.a(gc0.b.class, l0.class)).b(q.j(d0.a(gc0.b.class, Executor.class))).e(c.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        hc0.c cVarD4 = hc0.c.c(d0.a(gc0.d.class, l0.class)).b(q.j(d0.a(gc0.d.class, Executor.class))).e(d.a).d();
        Intrinsics.checkNotNullExpressionValue(cVarD4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return CollectionsKt.listOf(new hc0.c[]{cVarD, cVarD2, cVarD3, cVarD4});
    }
}
