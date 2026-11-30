package yj;

import android.content.Context;
import android.content.Intent;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.zip.ZipOutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsViewModel$createEmailIntent$1", f = "SettingsViewModel.kt", i = {}, l = {482}, m = "invokeSuspend", n = {}, s = {})
public final class d4 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ String k;
    public final /* synthetic */ o4 l;
    public final /* synthetic */ Context m;
    public final /* synthetic */ h3.a n;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsViewModel$createEmailIntent$1$1", f = "SettingsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ h3.a j;
        public final /* synthetic */ Intent k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h3.a aVar, Intent intent, Continuation continuation) {
            super(2, continuation);
            this.j = aVar;
            this.k = intent;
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
            this.j.invoke(this.k);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(String str, o4 o4Var, Context context, h3.a aVar, Continuation continuation) {
        super(2, continuation);
        this.k = str;
        this.l = o4Var;
        this.m = context;
        this.n = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d4(this.k, this.l, this.m, this.n, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            aj.a aVarD = aj.c.INSTANCE.d();
            if (aVarD != null) {
                aVarD.d();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.k);
            String str = File.separator;
            sb.append(str);
            sb.append("cs");
            String string = sb.toString();
            File file = new File(string, "debug-logs");
            File file2 = new File(string, "telemetry");
            File file3 = new File(string + str + "cs_debug_logs.zip");
            List<File> listListOf = CollectionsKt.listOf(new File[]{file, file2});
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file3)));
            try {
                for (File file4 : listListOf) {
                    String name = file4.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "folder.name");
                    o4.c(file4, name, zipOutputStream);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
                Intent intentA = o4.a(this.l, this.m, file3);
                kotlinx.coroutines.p2 p2VarC = kotlinx.coroutines.g1.c();
                a aVar = new a(this.n, intentA, null);
                this.j = 1;
                if (kotlinx.coroutines.i.g(p2VarC, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(zipOutputStream, th2);
                    throw th3;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
