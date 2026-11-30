package jt;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Ljt/a;", "Ljt/d;", "Lft/a;", "streamTypeAssembler", "<init>", "(Lft/a;)V", "Ljt/g;", "responseBuffer", StringUtils.EMPTY, "rawPacket", "Lwt/a;", "a", "(Ljt/g;[B)Lwt/a;", "Lft/a;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeAgtPayloadAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAgtPayloadAssembler.kt\ncom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,130:1\n127#1,2:133\n127#1,2:135\n127#1,2:137\n127#1,2:139\n127#1,2:141\n127#1,2:143\n127#1,2:145\n81#2,2:131\n83#2,2:147\n*S KotlinDebug\n*F\n+ 1 HawkeyeAgtPayloadAssembler.kt\ncom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler\n*L\n48#1:133,2\n55#1:135,2\n61#1:137,2\n89#1:139,2\n110#1:141,2\n115#1:143,2\n120#1:145,2\n44#1:131,2\n44#1:147,2\n*E\n"})
public final class a implements d {

    @NotNull
    private final ft.a streamTypeAssembler;

    /* JADX INFO: renamed from: jt.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0092a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a(@NotNull ft.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "streamTypeAssembler");
        this.streamTypeAssembler = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jt.d
    @NotNull
    public wt.a<byte[]> a(@NotNull g responseBuffer, @NotNull byte[] rawPacket) {
        int i;
        Intrinsics.checkNotNullParameter(responseBuffer, "responseBuffer");
        Intrinsics.checkNotNullParameter(rawPacket, "rawPacket");
        try {
            byte[] bArr = (byte[]) rawPacket.clone();
            h hVarA = this.streamTypeAssembler.a(bArr);
            if (hVarA == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            byte b = (byte) (bArr[0] & 15);
            LogInstrumentation.d("PayloadAssemblerDebug", "The streamtype is: " + hVarA + " and transactionId: " + ((int) b));
            int i2 = bArr[1];
            byte b2 = (byte) (i2 >> 4);
            i iVarA = i.INSTANCE.a((i2 & 15) >> 2);
            if (iVarA == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            LogInstrumentation.d("PayloadAssemblerDebug", "the transaction type was: " + iVarA);
            boolean z = bArr[1] & 1;
            if (responseBuffer.j(b) == null) {
                LogInstrumentation.d("PayloadAssemblerDebug", "Packets for transaction were null");
                if (C0092a.$EnumSwitchMapping$0[iVarA.ordinal()] == 1) {
                    responseBuffer.l(b, (bArr[3] << 8) | bArr[4] ? 1 : 0);
                    responseBuffer.k(b);
                    i = z == 0 ? bArr[5] : (bArr[5] << 8) | bArr[6];
                    int length = bArr.length;
                    for (int i3 = z == 0 ? 6 : 7; i3 < length; i3++) {
                        responseBuffer.m(b, bArr[i3]);
                    }
                } else {
                    LogInstrumentation.e("AGT", "The first packet of a new transaction must have transactionType = 00");
                    i = 0;
                }
            } else {
                LogInstrumentation.d("PayloadAssemblerDebug", "Packets for transaction were not null");
                if (b2 == responseBuffer.h(b) % 16) {
                    i = z == 0 ? bArr[2] : (bArr[2] << 8) | bArr[3];
                    int length2 = bArr.length;
                    for (int i4 = z == 0 ? 3 : 4; i4 < length2; i4++) {
                        responseBuffer.m(b, bArr[i4]);
                    }
                    responseBuffer.k(b);
                } else {
                    responseBuffer.f(b);
                    i = 0;
                }
            }
            int i5 = responseBuffer.i(b);
            int i6 = i5 - i;
            LogInstrumentation.d("PayloadAssemblerDebug", "remainingLength: " + i5 + " payloadLength: " + i);
            i iVar = i.LAST;
            byte[] byteArray = null;
            if (iVarA == iVar || i6 <= 0) {
                List<Byte> listJ = responseBuffer.j(b);
                byteArray = listJ != null ? CollectionsKt.toByteArray(listJ) : null;
                responseBuffer.f(b);
                LogInstrumentation.d("PayloadAssemblerDebug", "returning the transaction packets");
            } else {
                responseBuffer.l(b, i6);
                LogInstrumentation.d("PayloadAssemblerDebug", "transaction type last is " + (iVarA == iVar) + " and remainingLength: " + i6);
            }
            return new wt.a.Success(byteArray);
        } catch (Exception e) {
            return new wt.a.Failure(e);
        }
    }
}
