package p000;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0002\u001a%\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0086\b\u001a.\u0010\n\u001a\u0002H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u00012\b\u0010\u0010\u001a\u0004\u0018\u0001H\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0086\b¢\u0006\u0002\u0010\u0011\u001a\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0086\b\u001a9\u0010\u0012\u001a\u00020\u0013\"\b\b\u0000\u0010\u0002*\u00020\u00072\u0010\b\u0004\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00130\u0015H\u0086\b\u001aB\u0010\u0016\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u00022\b\u0010\u0017\u001a\u0004\u0018\u0001H\u00022\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0086\b¢\u0006\u0002\u0010\u0019\u001ad\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u001b0\u001a\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u0001H\u00022\b\u0010\u001c\u001a\u0004\u0018\u0001H\u001b2\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020\u000b0\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0086\b¢\u0006\u0002\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\u0086\b\u001a-\u0010 \u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u00022\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u0002H\u00020\u0015¢\u0006\u0002\b\"H\u0086\b¢\u0006\u0002\u0010#\u001a)\u0010$\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\u0002H\u00022\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020&\"\u0002H\u0002¢\u0006\u0002\u0010'\u001a-\u0010(\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020*0\u0015H\u0086\b\u001a>\u0010+\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u001b*\u0002H\u0002*\u0002H\u00022\u0006\u0010,\u001a\u0002H\u001b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020\u00130\u0015H\u0086\b¢\u0006\u0002\u0010-\u001a>\u0010.\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u001b*\u0002H\u0002*\u0002H\u00022\u0006\u0010,\u001a\u0002H\u001b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00130\u0015H\u0086\b¢\u0006\u0002\u0010-\u001a\u000f\u0010/\u001a\u00020\u000b*\u0004\u0018\u00010\u0007H\u0086\b\u001a\u000f\u00100\u001a\u00020\u000b*\u0004\u0018\u00010\u0007H\u0086\b\u001a\f\u00101\u001a\u00020\u000b*\u0004\u0018\u000102\u001a>\u00103\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\u0004\u0018\u0001H\u00022\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0086\b¢\u0006\u0002\u0010\u0019\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0002H\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u00064"}, d2 = {"asIterable", "", "T", "getAsIterable", "(Ljava/lang/Object;)Ljava/lang/Iterable;", "typeName", "", "", "getTypeName", "(Ljava/lang/Object;)Ljava/lang/String;", "expect", "", "b", "Lkotlin/Function0;", "block", "", "any", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "forEachWhileNotNull", "", "generator", "Lkotlin/Function1;", "getOrExit", "t", "condition", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/Pair;", "U", "u", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Lkotlin/Pair;", "nameOf", "withResources", "Lcom/assaabloy/mobilekeys/common/internal/util/Resources;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "anyOf", "ts", "", "(Ljava/lang/Object;[Ljava/lang/Object;)Z", "getSHA256Hash", "getter", "", "ifEqualsDo", "e", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "ifNotEqualsDo", "isNotNull", "isNull", "isNullOrEmptyJava", "", "orExit", "common-utils"}, k = 2, mv = {1, 1, 16})
public final class C0094 {

    /* JADX INFO: Add missing generic type declarations: [T, U] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήςς$ήήήήςςς, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0005\u001a\u0002H\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "U", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Z"}, k = 3, mv = {1, 1, 16})
    public static final class C0095<T, U> extends Lambda implements Function2<T, U, Boolean> {

        /* JADX INFO: renamed from: чч04470447чч0447, reason: contains not printable characters */
        public static final C0095 f431044704470447 = new C0095();

        public C0095() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(m672047C(obj, obj2));
        }

        /* JADX INFO: renamed from: ѼѼѼѼѼ047CѼ, reason: contains not printable characters */
        public final boolean m672047C(T t, U u) {
            return true;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήςς$ήήςςήςς, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    public static final class C0096<T> extends Lambda implements Function0<T> {

        /* JADX INFO: renamed from: ччч0447чч0447, reason: contains not printable characters */
        public final /* synthetic */ Function0 f43204470447;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0096(Function0 function0) {
            super(0);
            this.f43204470447 = function0;
        }

        public final T invoke() {
            return (T) this.f43204470447.invoke();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήςς$ήςήήςςς, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Z"}, k = 3, mv = {1, 1, 16})
    public static final class C0097<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: ч044704470447чч0447, reason: contains not printable characters */
        public static final C0097 f4330447044704470447 = new C0097();

        public C0097() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(m673047C047C(obj));
        }

        /* JADX INFO: renamed from: Ѽ047CѼѼѼ047CѼ, reason: contains not printable characters */
        public final boolean m673047C047C(T t) {
            return true;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήςς$ήςςςήςς, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Z"}, k = 3, mv = {1, 1, 16})
    public static final class C0098<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: ч0447ч0447чч0447, reason: contains not printable characters */
        public static final C0098 f434044704470447 = new C0098();

        public C0098() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(m674047C047C047C047C(obj));
        }

        /* JADX INFO: renamed from: Ѽ047C047C047C047CѼѼ, reason: contains not printable characters */
        public final boolean m674047C047C047C047C(T t) {
            return true;
        }
    }

    /* JADX INFO: renamed from: Ѽ047C047C047C047C047CѼ, reason: contains not printable characters */
    public static final <T, U extends T> void m651047C047C047C047C047C(T t, U u, Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("Xcg\\e", (char) (C0419.m1520046D046D046D() ^ 402053410), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (Intrinsics.areEqual(t, u)) {
            return;
        }
        function1.invoke(t);
    }

    /* JADX INFO: renamed from: Ѽ047C047C047CѼ047CѼ, reason: contains not printable characters */
    public static final <T> Iterable<T> m652047C047C047C047C(T t) {
        return CollectionsKt.listOf(t);
    }

    /* JADX INFO: renamed from: Ѽ047C047CѼ047C047CѼ, reason: contains not printable characters */
    public static final <T> T m653047C047C047C047C(T t, Function1<? super T, Boolean> function1, Function0 function0) {
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1557040F040F040F040F("\u001c'%\u001a\u001e(\u001c!\u001f", (char) (C0419.m1520046D046D046D() ^ 402053569), (char) (C0421.m1523046D046D046D046D() ^ (-2116079864)), (char) (C0420.m1522046D046D() ^ 831682818)));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1557040F040F040F040F("BMQFO", (char) (C0419.m1520046D046D046D() ^ 402053593), (char) (C0418.m1516046D046D046D() ^ 1672317545), (char) (C0420.m1522046D046D() ^ 831682816)));
        if (t != null && ((Boolean) function1.invoke(t)).booleanValue()) {
            return t;
        }
        function0.invoke();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ѽ047C047CѼѼ047CѼ, reason: contains not printable characters */
    public static final /* synthetic */ <T> T m654047C047C047C(T t, Function0 function0) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("\u0004\r\u000f\u0002\t", (char) (C0420.m1522046D046D() ^ 831682863), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        if (!(t instanceof Boolean)) {
            Intrinsics.reifiedOperationMarker(3, C0441.m1557040F040F040F040F("\u0017", (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0421.m1523046D046D046D046D() ^ (-2116079668)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            if (t instanceof Object) {
                return t;
            }
            function0.invoke();
            throw null;
        }
        boolean zBooleanValue = ((Boolean) t).booleanValue();
        if (!zBooleanValue) {
            function0.invoke();
            throw null;
        }
        T t2 = (T) Boolean.valueOf(zBooleanValue);
        Intrinsics.reifiedOperationMarker(1, C0441.m1559040F040F040F("t", (char) (C0418.m1516046D046D046D() ^ 1672317547), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        return t2;
    }

    /* JADX INFO: renamed from: Ѽ047C047CѼѼѼ047C, reason: contains not printable characters */
    public static final /* synthetic */ <T> String m655047C047C047C() {
        Intrinsics.reifiedOperationMarker(4, C0441.m1557040F040F040F040F("Y", (char) (C0418.m1516046D046D046D() ^ 1672317489), (char) (C0421.m1523046D046D046D046D() ^ (-2116079723)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        return Object.class.getSimpleName();
    }

    /* JADX INFO: renamed from: Ѽ047CѼ047C047C047CѼ, reason: contains not printable characters */
    public static final String m656047C047C047C047C(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, C0441.m1559040F040F040F("W'\u001a\u001a+Z*., \b\u001a-$", (char) (C0420.m1522046D046D() ^ 831682892), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        return obj.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: Ѽ047CѼ047CѼ047CѼ, reason: contains not printable characters */
    public static final boolean m657047C047C047C(boolean z, Function0 function0) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1557040F040F040F040F("\rM\f7k", (char) (C0420.m1522046D046D() ^ 831682858), (char) (C0418.m1516046D046D046D() ^ 1672317520), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        if (z) {
            return z;
        }
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: Ѽ047CѼ047CѼѼ047C, reason: contains not printable characters */
    public static final <T> T m658047C047C047C(T t, Function1<? super T, Boolean> function1, Function0 function0) {
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1557040F040F040F040F("~\f\f\u0003\t\u0015\u000b\u0012\u0012", (char) (C0420.m1522046D046D() ^ 831682945), (char) (C0419.m1520046D046D046D() ^ 402053438), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1557040F040F040F040F("\f\u0017\u001b\u0010\u0019", (char) (C0420.m1522046D046D() ^ 831682833), (char) (C0419.m1520046D046D046D() ^ 402053571), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        if (t != null && ((Boolean) function1.invoke(t)).booleanValue()) {
            return t;
        }
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: Ѽ047CѼѼ047C047CѼ, reason: contains not printable characters */
    public static /* synthetic */ Object m659047C047C047C(Object obj, Function1 function1, Function0 function0, int i, Object obj2) {
        if ((i & 2) != 0) {
            function1 = C0098.f434044704470447;
        }
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F(".97,0:.31", (char) (C0419.m1520046D046D046D() ^ 402053472), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1557040F040F040F040F("\u0015\u001e \u0013\u001a", (char) (C0419.m1520046D046D046D() ^ 402053626), (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        if (obj != null && ((Boolean) function1.invoke(obj)).booleanValue()) {
            return obj;
        }
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: Ѽ047CѼѼѼѼ047C, reason: contains not printable characters */
    public static final boolean m660047C047C(Object obj) {
        return obj == null;
    }

    /* JADX INFO: renamed from: ѼѼ047C047C047C047CѼ, reason: contains not printable characters */
    public static final <T, U extends T> void m661047C047C047C047C(T t, U u, Function1<? super U, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("dmobi", (char) (C0418.m1516046D046D046D() ^ 1672317640), (char) (C0420.m1522046D046D() ^ 831682823)));
        if (Intrinsics.areEqual(t, u)) {
            function1.invoke(t);
        }
    }

    /* JADX INFO: renamed from: ѼѼ047C047CѼ047CѼ, reason: contains not printable characters */
    public static final <T> void m662047C047C047C(Function0<? extends T> function0, Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("a\u0018\u0013e:|(2W", (char) (C0419.m1520046D046D046D() ^ 402053411), (char) (C0420.m1522046D046D() ^ 831682821)));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("dmsfq", (char) (C0419.m1520046D046D046D() ^ 402053466), (char) (C0420.m1522046D046D() ^ 831682817)));
        Iterator it = SequencesKt.generateSequence(new C0096(function0)).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    /* JADX INFO: renamed from: ѼѼ047C047CѼѼ047C, reason: contains not printable characters */
    public static final <T> T m663047C047C047C(Function1<? super C0086, ? extends T> function1) {
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("\n\u0015\u0019\u000e\u0017", (char) (C0418.m1516046D046D046D() ^ 1672317667), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        C0086 c0086 = new C0086();
        try {
            T t = (T) function1.invoke(c0086);
            CloseableKt.closeFinally(c0086, (Throwable) null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(c0086, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ѼѼ047CѼ047C047CѼ, reason: contains not printable characters */
    public static final <T, U> Pair<T, U> m664047C047C047C(T t, U u, Function2<? super T, ? super U, Boolean> function2, Function0 function0) {
        Intrinsics.checkParameterIsNotNull(function2, C0441.m1559040F040F040F("CPPGMYOVV", (char) (C0419.m1520046D046D046D() ^ 402053521), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("\u0006U,\u0007\t", (char) (C0420.m1522046D046D() ^ 831682989), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        if (t != null && u != null && ((Boolean) function2.invoke(t, u)).booleanValue()) {
            return new Pair<>(t, u);
        }
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: ѼѼ047CѼѼ047CѼ, reason: contains not printable characters */
    public static final <T> boolean m665047C047C(T t, T... tArr) {
        Intrinsics.checkParameterIsNotNull(tArr, C0441.m1559040F040F040F("\u00053", (char) (C0418.m1516046D046D046D() ^ 1672317634), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        return ArraysKt.contains(tArr, t);
    }

    /* JADX INFO: renamed from: ѼѼ047CѼѼѼ047C, reason: contains not printable characters */
    public static final boolean m666047C047C(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* JADX INFO: renamed from: ѼѼѼ047C047C047CѼ, reason: contains not printable characters */
    public static final <T> String m667047C047C047C(Iterable<? extends T> iterable, Function1<? super T, byte[]> function1) {
        Intrinsics.checkParameterIsNotNull(iterable, C0441.m1557040F040F040F040F("e.d'O,\u00045nGL\tnk31*:o", (char) (C0418.m1516046D046D046D() ^ 1672317610), (char) (C0420.m1522046D046D() ^ 831683029), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("\u0010]:#\u00045", (char) (C0419.m1520046D046D046D() ^ 402053425), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        SHA256Digest sHA256Digest = new SHA256Digest();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) function1.invoke(it.next());
            sHA256Digest.update(bArr, 0, bArr.length);
        }
        byte[] bArr2 = new byte[sHA256Digest.getDigestSize()];
        sHA256Digest.doFinal(bArr2, 0);
        String base64String = Base64.toBase64String(bArr2);
        Intrinsics.checkExpressionValueIsNotNull(base64String, C0441.m1559040F040F040F(" >O@\u0010\r\u0006KE\u00175F7\u0007\u0004\"B?591p0(9-l", (char) (C0419.m1520046D046D046D() ^ 402053578), (char) (C0420.m1522046D046D() ^ 831682819)));
        return base64String;
    }

    /* JADX INFO: renamed from: ѼѼѼ047CѼ047CѼ, reason: contains not printable characters */
    public static final boolean m668047C047C(Function0<Boolean> function0, Function0 function1) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("6", (char) (C0421.m1523046D046D046D046D() ^ (-2116079696)), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1557040F040F040F040F("OXZMT", (char) (C0419.m1520046D046D046D() ^ 402053618), (char) (C0420.m1522046D046D() ^ 831682921), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
        if (zBooleanValue) {
            return zBooleanValue;
        }
        function1.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: ѼѼѼ047CѼѼ047C, reason: contains not printable characters */
    public static /* synthetic */ Object m669047C047C(Object obj, Function1 function1, Function0 function0, int i, Object obj2) {
        if ((i & 1) != 0) {
            function1 = C0097.f4330447044704470447;
        }
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("9DB7;E9><", (char) (C0421.m1523046D046D046D046D() ^ (-2116079695)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("<EG:A", (char) (C0421.m1523046D046D046D046D() ^ (-2116079818)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        if (obj != null && ((Boolean) function1.invoke(obj)).booleanValue()) {
            return obj;
        }
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: ѼѼѼѼ047C047CѼ, reason: contains not printable characters */
    public static /* synthetic */ Pair m670047C047C(Object obj, Object obj2, Function2 function2, Function0 function0, int i, Object obj3) {
        if ((i & 4) != 0) {
            function2 = C0095.f431044704470447;
        }
        Intrinsics.checkParameterIsNotNull(function2, C0441.m1557040F040F040F040F("1>>5;G=DD", (char) (C0421.m1523046D046D046D046D() ^ (-2116079644)), (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (C0420.m1522046D046D() ^ 831682816)));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("{\u0007\u000b\u007f\t", (char) (C0418.m1516046D046D046D() ^ 1672317560), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (obj != null && obj2 != null && ((Boolean) function2.invoke(obj, obj2)).booleanValue()) {
            return new Pair(obj, obj2);
        }
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: ѼѼѼѼѼѼ047C, reason: contains not printable characters */
    public static final boolean m671047C(Object obj) {
        return obj != null;
    }
}
