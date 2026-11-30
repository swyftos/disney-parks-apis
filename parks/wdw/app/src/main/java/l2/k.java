package l2;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.i;
import po0.s0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a<\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\t\u001a\u00020\b2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001a\u001a\u00020\u0015*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017\"\u0015\u0010\u001d\u001a\u00020\u0015*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"T", "Lpo0/i;", "Lkotlinx/coroutines/p0;", "scope", "initialValue", "Lpo0/d0;", "f", "(Lpo0/i;Lkotlinx/coroutines/p0;Ljava/lang/Object;)Lpo0/d0;", "", "interval", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "e", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "defaultValue", "d", "(II)I", "Lkotlin/String$Companion;", "", "a", "(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/lang/String;", "EMPTY_STRING", "c", "SPACE", "b", "(Ljava/lang/String;)Ljava/lang/String;", "initials", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeneralUtilsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeneralUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/GeneralUtilsExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1#2:85\n774#3:86\n865#3,2:87\n*S KotlinDebug\n*F\n+ 1 GeneralUtilsExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/GeneralUtilsExtKt\n*L\n42#1:86\n42#1:87,2\n*E\n"})
public final class k {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.GeneralUtilsExtKt", f = "GeneralUtilsExt.kt", i = {0, 0}, l = {68, 71}, m = "minimumWait", n = {"interval", "startTime"}, s = {"J$0", "J$1"}, v = 1)
    static final class a<T> extends ContinuationImpl {
        long o;
        long p;
        Object q;
        /* synthetic */ Object r;
        int s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.s |= Integer.MIN_VALUE;
            return k.e(0L, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.GeneralUtilsExtKt$mutableStateIn$1", f = "GeneralUtilsExt.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ i<T> p;
        final /* synthetic */ d0<T> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(i<? extends T> iVar, d0<T> d0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = iVar;
            this.q = d0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<T> iVar = this.p;
                d0<T> d0Var = this.q;
                this.o = 1;
                if (iVar.collect(d0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final String a(@NotNull StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return "";
    }

    @NotNull
    public static final String b(@NotNull String str) {
        String upperCase;
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default(StringsKt.trim(str).toString(), new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String upperCase2 = "";
        if (arrayList.isEmpty()) {
            upperCase = "";
        } else {
            String strValueOf = String.valueOf(StringsKt.first((CharSequence) CollectionsKt.first(arrayList)));
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        if (arrayList.size() > 1) {
            String strValueOf2 = String.valueOf(StringsKt.first((CharSequence) CollectionsKt.last(arrayList)));
            Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
            upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        }
        return upperCase + upperCase2;
    }

    @NotNull
    public static final String c(@NotNull StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return StringUtils.SPACE;
    }

    public static final int d(int i, int i2) {
        return i < 0 ? i2 : i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public static final <T> Object e(long j, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        a aVar;
        long j2;
        long j3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            long jA = l.a.a();
            aVar.o = j;
            aVar.p = jA;
            aVar.s = 1;
            objInvoke = function1.invoke(aVar);
            if (objInvoke != coroutine_suspended) {
                j2 = j;
                j3 = jA;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = aVar.q;
            ResultKt.throwOnFailure(objInvoke);
            return obj;
        }
        j3 = aVar.p;
        long j4 = aVar.o;
        ResultKt.throwOnFailure(objInvoke);
        j2 = j4;
        long jCoerceIn = RangesKt.coerceIn(j2 - (l.a.a() - j3), 0L, j2);
        aVar.q = objInvoke;
        aVar.s = 2;
        return z0.b(jCoerceIn, aVar) == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    @NotNull
    public static final <T> d0<T> f(@NotNull i<? extends T> iVar, @NotNull p0 p0Var, T t) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        d0<T> d0VarA = s0.a(t);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(iVar, d0VarA, null), 3, (Object) null);
        return d0VarA;
    }
}
