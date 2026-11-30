package com.disney.wdpro.ma.orion.domain.repositories.virtual_queue;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQRepositoryImpl;
import com.disney.wdpro.ma.support.core.result.Result;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepository;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", "queueId", "boardingGroupId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getQueueIdPositionHash", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVQRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,24:1\n27#2,5:25\n*S KotlinDebug\n*F\n+ 1 OrionVQRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQRepositoryImpl\n*L\n13#1:25,5\n*E\n"})
public final class OrionVQRepositoryImpl implements OrionVQRepository {

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionVQRepositoryImpl(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getQueueIdPositionHash$lambda$0$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQRepository
    @NotNull
    public Result<String> getQueueIdPositionHash(@NotNull String queueId, @NotNull String boardingGroupId) {
        Intrinsics.checkNotNullParameter(queueId, "queueId");
        Intrinsics.checkNotNullParameter(boardingGroupId, "boardingGroupId");
        o oVar = this.crashHelper;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);
            byte[] bytes = (StringsKt.substringBefore$default(queueId, ";", (String) null, 2, (Object) null) + boardingGroupId).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            String strSubstring = ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: f10.a
                public final Object invoke(Object obj) {
                    return OrionVQRepositoryImpl.getQueueIdPositionHash$lambda$0$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null).substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new Result.Success(strSubstring);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
