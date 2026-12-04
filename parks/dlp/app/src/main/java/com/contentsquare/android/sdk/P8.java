package com.contentsquare.android.sdk;

import com.allegion.accesssdk.BuildConfig;
import com.contentsquare.android.api.CsWebViewTagInjector;
import com.contentsquare.android.core.features.http.HttpResponse;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.webviewbridge.WebViewTagDownloader$execute$1", f = "WebViewTagDownloader.kt", i = {}, l = {48, 58}, m = "invokeSuspend", n = {}, s = {})
public final class P8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ Q8 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Function0<Unit> f;
    public final /* synthetic */ Function1<String, Unit> g;
    public final /* synthetic */ Function0<Unit> h;

    @DebugMetadata(c = "com.contentsquare.android.internal.features.webviewbridge.WebViewTagDownloader$execute$1$1", f = "WebViewTagDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWebViewTagDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewTagDownloader.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewTagDownloader$execute$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function1<? super String, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.a = str;
            this.b = function1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.a, this.b, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            String str = this.a;
            if (str == null) {
                return null;
            }
            this.b.invoke(str);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.features.webviewbridge.WebViewTagDownloader$execute$1$2$1", f = "WebViewTagDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.a = function0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.a, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.a.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P8(Q8 q8, String str, String str2, String str3, CsWebViewTagInjector.a aVar, Function1 function1, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.b = q8;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = aVar;
        this.g = function1;
        this.h = function0;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new P8(this.b, this.c, this.d, this.e, (CsWebViewTagInjector.a) this.f, this.g, this.h, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0165  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bb A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0165, please report this as an issue */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Unit unit;
        String stringResponse;
        Q8 q8;
        MainCoroutineDispatcher main;
        b bVar;
        OutputStreamWriter outputStreamWriter;
        String text;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Q8 q9 = this.b;
            String str = this.c;
            StringBuilder sb = new StringBuilder();
            sb.append(q9.c);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            sb.append(".js");
            unit = null;
            if (new File(sb.toString()).exists()) {
                Q8 q10 = this.b;
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(new File(q10.c + str2 + this.c + ".js")), Charsets.UTF_8);
                    try {
                        text = TextStreamsKt.readText(inputStreamReader);
                        CloseableKt.closeFinally(inputStreamReader, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStreamReader, th);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    q10.e.e("Failed to read local tag data");
                    text = null;
                }
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                a aVar = new a(text, this.g, null);
                this.a = 1;
                if (BuildersKt.withContext(main2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            Q8 q11 = this.b;
            String str3 = this.c;
            q11.getClass();
            String str4 = "https://t.contentsquare.net/uxa/" + str3 + ".js";
            Q8 q12 = this.b;
            String str5 = this.d;
            String str6 = this.c;
            String str7 = this.e;
            q12.getClass();
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            if (str5 != null && Intrinsics.areEqual(q12.b.getBuildType(), BuildConfig.FLAVOR)) {
                mapCreateMapBuilder.put("uid", str5);
            }
            HttpResponse httpResponsePerformHttpGet = q12.a.performHttpGet(str4, MapsKt.build(mapCreateMapBuilder));
            int status = httpResponsePerformHttpGet.getStatus();
            if (status == 200) {
                stringResponse = httpResponsePerformHttpGet.getStringResponse();
                if (stringResponse != null) {
                    q12.e.d("Got remote tag: " + str6);
                }
                if (stringResponse != null) {
                    q8 = this.b;
                    String str8 = this.c;
                    Function0<Unit> function0 = this.h;
                    try {
                        outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(q8.c + str2 + str8 + ".js")), Charsets.UTF_8);
                        try {
                            outputStreamWriter.write(stringResponse);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStreamWriter, (Throwable) null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(outputStreamWriter, th3);
                                throw th4;
                            }
                        }
                    } catch (IOException unused2) {
                        q8.e.e("Failed to save tag data");
                    }
                    main = Dispatchers.getMain();
                    bVar = new b(function0, null);
                    this.a = 2;
                    if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unit = Unit.INSTANCE;
                }
            } else if (status != 304) {
                if (status != 404) {
                    q12.e.w("Failed to get the Contentsquare tag from server: " + httpResponsePerformHttpGet.getStatus() + " HTTP code.");
                } else {
                    q12.e.e("Got HTTP_NOT_FOUND for endpoint " + str4);
                    q12.e.p("Tag for package name '" + str7 + "' could not be retrieved. A Contentsquare project mightnot have been created for you yet. Send your package name to your Contentsquare contact.");
                }
            }
            stringResponse = null;
            if (stringResponse != null) {
                q8 = this.b;
                String str9 = this.c;
                Function0<Unit> function1 = this.h;
                outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(q8.c + str2 + str9 + ".js")), Charsets.UTF_8);
                outputStreamWriter.write(stringResponse);
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamWriter, (Throwable) null);
                main = Dispatchers.getMain();
                bVar = new b(function1, null);
                this.a = 2;
                if (BuildersKt.withContext(main, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                unit = Unit.INSTANCE;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this.f.invoke();
        }
        return Unit.INSTANCE;
    }
}
