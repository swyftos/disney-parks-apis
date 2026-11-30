package com.venuenext.vncoredata.data.storage;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/venuenext/vncoredata/data/storage/VNCryptoHelper;", Utils.Str.EMPTY_STRING, "()V", "Companion", "vncore_release"}, k = 1, mv = {1, 9, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class VNCryptoHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\f"}, d2 = {"Lcom/venuenext/vncoredata/data/storage/VNCryptoHelper$Companion;", Utils.Str.EMPTY_STRING, "()V", "decryptAESGCM256", Utils.Str.EMPTY_STRING, "inputStream", "Ljava/io/InputStream;", "decryptKey", Utils.Str.EMPTY_STRING, "hexStringToBinary", "value", "readGCMKeyFromInputStream", "vncore_release"}, k = 1, mv = {1, 9, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @Instrumented
    @SourceDebugExtension({"SMAP\nVNCryptoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VNCryptoHelper.kt\ncom/venuenext/vncoredata/data/storage/VNCryptoHelper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1549#2:54\n1620#2,3:55\n*S KotlinDebug\n*F\n+ 1 VNCryptoHelper.kt\ncom/venuenext/vncoredata/data/storage/VNCryptoHelper$Companion\n*L\n19#1:54\n19#1:55,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String decryptAESGCM256$default(Companion companion, InputStream inputStream, byte[] bArr, int i, Object obj) {
            if ((i & 2) != 0) {
                bArr = null;
            }
            return companion.decryptAESGCM256(inputStream, bArr);
        }

        private final byte[] readGCMKeyFromInputStream(InputStream inputStream) throws IOException {
            byte[] bArr = new byte[32];
            inputStream.read(bArr);
            return bArr;
        }

        @NotNull
        public final String decryptAESGCM256(@NotNull InputStream inputStream, @Nullable byte[] decryptKey) {
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            try {
                byte[] bArr = new byte[12];
                if (decryptKey == null) {
                    decryptKey = readGCMKeyFromInputStream(inputStream);
                }
                if (inputStream.read(bArr) != 12) {
                    return Utils.Str.EMPTY_STRING;
                }
                int iAvailable = inputStream.available();
                byte[] bArr2 = new byte[iAvailable];
                if (inputStream.read(bArr2) != iAvailable) {
                    return Utils.Str.EMPTY_STRING;
                }
                Cipher cipher = Cipher.getInstance("AES_256/GCM/NoPadding");
                cipher.init(2, new SecretKeySpec(decryptKey, "AES"), new GCMParameterSpec(n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER, bArr));
                byte[] bArrDoFinal = cipher.doFinal(bArr2);
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                return new String(bArrDoFinal, Charsets.UTF_8);
            } catch (Exception e) {
                LogInstrumentation.e("VNCrypto", "VNCryptoHelper: Failed to decrypt VN provided configuration file. Exception: " + e.getLocalizedMessage());
                return Utils.Str.EMPTY_STRING;
            }
        }

        @NotNull
        public final byte[] hexStringToBinary(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                List listChunked = StringsKt.chunked(StringsKt.trim(value).toString(), 2);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
                Iterator it = listChunked.iterator();
                while (it.hasNext()) {
                    arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next(), CharsKt.checkRadix(16))));
                }
                return CollectionsKt.toByteArray(arrayList);
            } catch (Exception e) {
                LogInstrumentation.e("VNCryptoHelper", "Failed to decode key", e);
                return new byte[0];
            }
        }

        private Companion() {
        }
    }
}
