package ql0;

import bm0.c;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u000f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u0019"}, d2 = {"Lql0/a;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "e", "Ljava/io/BufferedReader;", "d", "()Ljava/io/BufferedReader;", "T", "obfuscatedObject", "Lpl0/a;", "deobfuscator", "Lkotlin/Function1;", "callback", "c", "(Ljava/lang/Object;Lpl0/a;Lkotlin/jvm/functions/Function1;)V", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "b", "Ljava/util/Map;", "classMap", "Lbm0/c;", "Lbm0/c;", "deobfuscatorExecutor", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nDeobfuscationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeobfuscationManager.kt\nio/heap/autocapture/processing/deobfuscation/DeobfuscationManager\n+ 2 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,106:1\n52#2:107\n1#3:108\n1295#4,2:109\n*S KotlinDebug\n*F\n+ 1 DeobfuscationManager.kt\nio/heap/autocapture/processing/deobfuscation/DeobfuscationManager\n*L\n24#1:107\n24#1:108\n26#1:109,2\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Map<String, String> classMap = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final c deobfuscatorExecutor;

    /* JADX INFO: renamed from: ql0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "T", "invoke"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    static final class C0046a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<T, Unit> l;
        final /* synthetic */ T p;
        final /* synthetic */ pl0.a<T> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0046a(Function1<? super T, Unit> function1, T t, pl0.a<T> aVar) {
            super(0);
            this.l = function1;
            this.p = t;
            this.q = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (a.classMap.isEmpty()) {
                this.l.invoke(this.p);
            } else {
                this.l.invoke(this.q.a(this.p, a.classMap));
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    static final class b extends Lambda implements Function0<Unit> {
        public static final b l = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            a.a.e();
        }
    }

    static {
        c cVar = new c(null, 1, null);
        cVar.c(b.l);
        deobfuscatorExecutor = cVar;
    }

    private a() {
    }

    private final BufferedReader d() {
        InputStream resourceAsStream = a.class.getResourceAsStream("/com/heapanalytics/android/internal/heap_class_mappings.txt");
        if (resourceAsStream == null) {
            return null;
        }
        return new BufferedReader(new InputStreamReader(resourceAsStream));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        BufferedReader bufferedReaderD = d();
        Unit unit = null;
        if (bufferedReaderD != null) {
            try {
                try {
                    for (String str : TextStreamsKt.lineSequence(bufferedReaderD)) {
                        if (!StringsKt.isBlank(str)) {
                            String strSubstring = str.substring(0, str.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            List listSplit$default = StringsKt.split$default(strSubstring, new String[]{"->"}, false, 0, 6, (Object) null);
                            if (listSplit$default.size() == 2 && !StringsKt.isBlank((CharSequence) listSplit$default.get(0)) && !StringsKt.isBlank((CharSequence) listSplit$default.get(1))) {
                                classMap.put(StringsKt.trim((String) listSplit$default.get(1)).toString(), StringsKt.trim((String) listSplit$default.get(0)).toString());
                            }
                        }
                    }
                } catch (IOException e) {
                    cm0.b.b(cm0.b.a, "Error generating class map.", null, e, 2, null);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReaderD, null);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReaderD, th);
                    throw th2;
                }
            }
        }
        if (unit == null) {
            cm0.b.b(cm0.b.a, "Class mapping file not found. Obfuscated classes will not be deobfuscated.", null, null, 6, null);
        }
    }

    public final <T> void c(T obfuscatedObject, @NotNull pl0.a<T> deobfuscator, @NotNull Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(deobfuscator, "deobfuscator");
        Intrinsics.checkNotNullParameter(callback, "callback");
        deobfuscatorExecutor.c(new C0046a(callback, obfuscatedObject, deobfuscator));
    }
}
