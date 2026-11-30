package lm;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007R\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Llm/g;", "", "<init>", "()V", "", "plaintext", "b", "(Ljava/lang/String;)Ljava/lang/String;", "encryptedText", "a", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEncryptionDecryptionHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EncryptionDecryptionHandlerImpl.kt\ncom/disney/wdpro/commons/security/EncryptionDecryptionHandlerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public final class g {

    @NotNull
    public static final g INSTANCE = new g();
    private static final String TAG = g.class.getName();

    private g() {
    }

    @Nullable
    public String a(@NotNull String encryptedText) {
        Object obj;
        Intrinsics.checkNotNullParameter(encryptedText, "encryptedText");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(e.INSTANCE.c(encryptedText, "com.disney.wdpro.commons"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    @Nullable
    public String b(@NotNull String plaintext) {
        Object obj;
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(e.INSTANCE.e(plaintext, "com.disney.wdpro.commons"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }
}
