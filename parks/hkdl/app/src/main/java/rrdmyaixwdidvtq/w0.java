package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a&\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a&\u0010\b\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a/\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082\b\u001a%\u0010\f\u001a\u00020\u0007*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0082\b\u001a&\u0010\r\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¨\u0006\u000e"}, d2 = {"debug", "", "Lcom/inmobile/sse/logging/Bio$Companion;", "error", "", "messageLazy", "Lkotlin/Function0;", "", "info", "logAtLevel", "logLevel", "", "resolveMessage", "warn", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBioSugar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BioSugar.kt\ncom/inmobile/sse/logging/BioSugarKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n30#1:49\n41#1,4:50\n45#1:55\n31#1,5:56\n30#1:61\n41#1,4:62\n45#1:67\n31#1,5:68\n30#1:73\n41#1,4:74\n45#1:79\n31#1,5:80\n30#1:85\n41#1,4:86\n45#1:91\n31#1,5:92\n41#1,4:97\n45#1:102\n41#1,5:103\n1#2:54\n1#2:66\n1#2:78\n1#2:90\n1#2:101\n1#2:108\n*S KotlinDebug\n*F\n+ 1 BioSugar.kt\ncom/inmobile/sse/logging/BioSugarKt\n*L\n7#1:49\n7#1:50,4\n7#1:55\n7#1:56,5\n11#1:61\n11#1:62,4\n11#1:67\n11#1:68,5\n15#1:73\n15#1:74,4\n15#1:79\n15#1:80,5\n19#1:85\n19#1:86,4\n19#1:91\n19#1:92,5\n30#1:97,4\n30#1:102\n30#1:103,5\n7#1:54\n11#1:66\n15#1:78\n19#1:90\n30#1:101\n*E\n"})
public final class w0 {
    public static int a = 78;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    public static int a() {
        return 1;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 77;
    }

    public static /* synthetic */ void d(s0.a aVar, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        int i2 = a;
        if ((i2 * (c + i2)) % d != 0) {
            a = c();
            int iC = c();
            b = iC;
            int i3 = a;
            if (((c + i3) * i3) % d != iC) {
                a = c();
                b = 78;
            }
        }
        h(aVar, th, function0);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    public static final void e(s0.a aVar, Throwable th, Function0<String> messageLazy) {
        Object objM21constructorimpl;
        String localizedMessage;
        int i = a;
        if (((c + i) * i) % d != b) {
            a = 15;
            b = c();
        }
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(messageLazy, "messageLazy");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(messageLazy.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
        if (thM24exceptionOrNullimpl != null) {
            aVar.m("Error resolving message", new Object[0]);
            aVar.f(thM24exceptionOrNullimpl);
            if (th == null || (localizedMessage = th.getLocalizedMessage()) == null) {
                objM21constructorimpl = "(No error description available)";
            } else {
                Intrinsics.checkNotNullExpressionValue(localizedMessage, "localizedMessage");
                if (StringsKt.isBlank(localizedMessage)) {
                    objM21constructorimpl = localizedMessage;
                    objM21constructorimpl = null;
                }
                if (objM21constructorimpl == null) {
                    objM21constructorimpl = "(No error description available)";
                }
            }
        }
        aVar.e(4, (String) objM21constructorimpl, new Object[0]);
        if (th != null) {
            aVar.n(4, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    public static final void f(s0.a aVar, Throwable th, Function0<String> messageLazy) {
        Object objM21constructorimpl;
        String localizedMessage;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(messageLazy, "messageLazy");
        int i = a;
        if (((c + i) * i) % d != b) {
            a = c();
            b = c();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(messageLazy.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th2));
        }
        if (((c() + c) * c()) % d != b) {
            a = c();
            b = c();
        }
        Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
        if (thM24exceptionOrNullimpl != null) {
            aVar.m("Error resolving message", new Object[0]);
            aVar.f(thM24exceptionOrNullimpl);
            if (th == null || (localizedMessage = th.getLocalizedMessage()) == null) {
                objM21constructorimpl = "(No error description available)";
            } else {
                Intrinsics.checkNotNullExpressionValue(localizedMessage, "localizedMessage");
                if (StringsKt.isBlank(localizedMessage)) {
                    objM21constructorimpl = localizedMessage;
                    objM21constructorimpl = null;
                }
                if (objM21constructorimpl == null) {
                    objM21constructorimpl = "(No error description available)";
                }
            }
        }
        aVar.e(6, (String) objM21constructorimpl, new Object[0]);
        if (th != null) {
            aVar.n(6, th);
        }
    }

    public static /* synthetic */ void g(s0.a aVar, Throwable th, Function0 function0, int i, Object obj) {
        int i2 = i & 1;
        int iC = c();
        int i3 = c;
        if ((iC * (iC + i3)) % d != 0) {
            a = 64;
            b = 88;
            if ((64 * (i3 + 64)) % b() != 0) {
                a = 68;
                b = 86;
            }
        }
        if (i2 != 0) {
            th = null;
        }
        e(aVar, th, function0);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    public static final void h(s0.a aVar, Throwable th, Function0<String> messageLazy) {
        Object objM21constructorimpl;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(messageLazy, "messageLazy");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(messageLazy.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
        if (thM24exceptionOrNullimpl != null) {
            aVar.m("Error resolving message", new Object[0]);
            aVar.f(thM24exceptionOrNullimpl);
            if (th != null) {
                String localizedMessage = th.getLocalizedMessage();
                int i = a;
                if ((i * (c + i)) % d != 0) {
                    a = c();
                    b = 50;
                }
                if (localizedMessage != null) {
                    Intrinsics.checkNotNullExpressionValue(localizedMessage, "localizedMessage");
                    int i2 = a;
                    if ((i2 * (c + i2)) % b() != 0) {
                        a = c();
                        b = c();
                    }
                    boolean zIsBlank = StringsKt.isBlank(localizedMessage);
                    objM21constructorimpl = localizedMessage;
                    if (zIsBlank) {
                        objM21constructorimpl = null;
                    }
                    if (objM21constructorimpl == null) {
                        objM21constructorimpl = "(No error description available)";
                    }
                } else {
                    objM21constructorimpl = "(No error description available)";
                }
            } else {
                objM21constructorimpl = "(No error description available)";
            }
        }
        aVar.e(5, (String) objM21constructorimpl, new Object[0]);
        if (th != null) {
            aVar.n(5, th);
        }
    }

    public static /* synthetic */ void i(s0.a aVar, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        int i2 = a;
        if (((c + i2) * i2) % d != b) {
            a = 67;
            b = c();
        }
        int i3 = a;
        if ((i3 * (a() + i3)) % d != 0) {
            a = 6;
            b = 81;
        }
        f(aVar, th, function0);
    }
}
