package yj;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.webviewbridge.WebViewTagDownloader$execute$1", f = "WebViewTagDownloader.kt", i = {}, l = {48, 58}, m = "invokeSuspend", n = {}, s = {})
public final class qb extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ dc k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ ai.g.b o;
    public final /* synthetic */ Function1<String, Unit> p;
    public final /* synthetic */ Function0<Unit> q;

    @DebugMetadata(c = "com.contentsquare.android.internal.features.webviewbridge.WebViewTagDownloader$execute$1$1", f = "WebViewTagDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWebViewTagDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewTagDownloader.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewTagDownloader$execute$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String j;
        public final /* synthetic */ Function1<String, Unit> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function1<? super String, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = str;
            this.k = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.j, this.k, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.j, this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            String str = this.j;
            if (str == null) {
                return null;
            }
            this.k.invoke(str);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.features.webviewbridge.WebViewTagDownloader$execute$1$2$1", f = "WebViewTagDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.j = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.j, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.j, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.j.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(dc dcVar, String str, String str2, String str3, ai.g.b bVar, Function1 function1, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.k = dcVar;
        this.l = str;
        this.m = str2;
        this.n = str3;
        this.o = bVar;
        this.p = function1;
        this.q = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qb(this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0165  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
    
        if (kotlinx.coroutines.i.g(r1, r2, r12) == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b9, code lost:
    
        if (kotlinx.coroutines.i.g(r13, r1, r12) == r0) goto L59;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0165, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        String stringResponse;
        dc dcVar;
        OutputStreamWriter outputStreamWriter;
        String text;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            dc dcVar2 = this.k;
            String str = this.l;
            StringBuilder sb = new StringBuilder();
            sb.append(dcVar2.c);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            sb.append(".js");
            unit = null;
            if (new File(sb.toString()).exists()) {
                dc dcVar3 = this.k;
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(new File(dcVar3.c + str2 + this.l + ".js")), Charsets.UTF_8);
                    try {
                        text = TextStreamsKt.readText(inputStreamReader);
                        CloseableKt.closeFinally(inputStreamReader, (Throwable) null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(inputStreamReader, th2);
                            throw th3;
                        }
                    }
                } catch (IOException unused) {
                    dcVar3.e.h("Failed to read local tag data");
                    text = null;
                }
                kotlinx.coroutines.p2 p2VarC = kotlinx.coroutines.g1.c();
                a aVar = new a(text, this.p, null);
                this.j = 1;
            } else {
                dc dcVar4 = this.k;
                String str3 = this.l;
                dcVar4.getClass();
                String str4 = "https://t.contentsquare.net/uxa/" + str3 + ".js";
                dc dcVar5 = this.k;
                String str5 = this.m;
                String str6 = this.l;
                String str7 = this.n;
                dcVar5.getClass();
                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                if (str5 != null && Intrinsics.areEqual(dcVar5.b.a(), "qa")) {
                    mapCreateMapBuilder.put("uid", str5);
                }
                zi.d dVarD = dcVar5.a.d(str4, MapsKt.build(mapCreateMapBuilder));
                int status = dVarD.getStatus();
                if (status == 200) {
                    stringResponse = dVarD.getStringResponse();
                    if (stringResponse != null) {
                        dcVar5.e.f("Got remote tag: " + str6);
                    }
                    if (stringResponse != null) {
                        dcVar = this.k;
                        String str8 = this.l;
                        Function0<Unit> function0 = this.q;
                        try {
                            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(dcVar.c + str2 + str8 + ".js")), Charsets.UTF_8);
                            try {
                                outputStreamWriter.write(stringResponse);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStreamWriter, (Throwable) null);
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    CloseableKt.closeFinally(outputStreamWriter, th4);
                                    throw th5;
                                }
                            }
                        } catch (IOException unused2) {
                            dcVar.e.h("Failed to save tag data");
                        }
                        kotlinx.coroutines.p2 p2VarC2 = kotlinx.coroutines.g1.c();
                        b bVar = new b(function0, null);
                        this.j = 2;
                    }
                } else if (status != 304) {
                    if (status != 404) {
                        dcVar5.e.l("Failed to get the Contentsquare tag from server: " + dVarD.getStatus() + " HTTP code.");
                    } else {
                        dcVar5.e.h("Got HTTP_NOT_FOUND for endpoint " + str4);
                        dcVar5.e.k("Tag for package name '" + str7 + "' could not be retrieved. A Contentsquare project mightnot have been created for you yet. Send your package name to your Contentsquare contact.");
                    }
                }
                stringResponse = null;
                if (stringResponse != null) {
                    dcVar = this.k;
                    String str9 = this.l;
                    Function0<Unit> function1 = this.q;
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(dcVar.c + str2 + str9 + ".js")), Charsets.UTF_8);
                    outputStreamWriter.write(stringResponse);
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStreamWriter, (Throwable) null);
                    kotlinx.coroutines.p2 p2VarC3 = kotlinx.coroutines.g1.c();
                    b bVar2 = new b(function1, null);
                    this.j = 2;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        unit = Unit.INSTANCE;
        if (unit == null) {
            this.o.invoke();
        }
        return Unit.INSTANCE;
    }
}
